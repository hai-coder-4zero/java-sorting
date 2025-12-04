package sorting;

import java.io.File;
import java.util.Arrays;

public class DemoMain {

    public static void main(String[] args) throws Exception {

        CSVLogger logger = new CSVLogger("sorting_results.csv");

        Sorter quick = new QuickSort();
        Sorter heap = new HeapSort();
        ExternalMergeSort external = new ExternalMergeSort();

        int[] sizes = {10000, 20000, 50000};
        String[] types = {"RANDOM", "SORTED", "REVERSED"};
        int runs = 2;

        for (int size : sizes) {
            for (String type : types) {
                for (int run = 1; run <= runs; run++) {

                    int[] data;
                    switch (type) {
                        case "RANDOM":
                            data = DataGenerator.randomArray(size, size * 10);
                            break;
                        case "SORTED":
                            data = DataGenerator.sortedArray(size);
                            break;
                        case "REVERSED":
                            data = DataGenerator.reversedArray(size);
                            break;
                        default:
                            data = DataGenerator.randomArray(size, size * 10);
                            break;
                    }

                    measureAndLog(quick, data, logger, size, type, run);
                    measureAndLog(heap, data, logger, size, type, run);

                    File in = File.createTempFile("ems_in_", ".txt");
                    File out = File.createTempFile("ems_out_", ".txt");
                    try {
                        DataGenerator.writeArrayToFile(data, in);

                        long t0 = System.nanoTime();
                        external.sortFile(in, out, 500_000);
                        long t1 = System.nanoTime();

                        long timeMs = (t1 - t0) / 1_000_000;
                        logger.log(size, type, "ExternalMergeSort", run, timeMs, 0);

                    } finally {
                        in.delete();
                        out.delete();
                    }
                }
            }
        }

        System.out.println("Hoàn thành. Kết quả lưu tại: sorting_results.csv");
    }

    private static void measureAndLog(Sorter sorter, int[] original, CSVLogger logger, int size, String type, int run) {
        int[] arr = Arrays.copyOf(original, original.length);

        long memBefore = MemoryUtils.usedMemoryBytes();

        long t0 = System.nanoTime();
        sorter.sort(arr);
        long t1 = System.nanoTime();

        long memAfter = MemoryUtils.usedMemoryBytes();

        long timeMs = (t1 - t0) / 1_000_000;
        long memUsed = Math.max(0, memAfter - memBefore);

        logger.log(size, type, sorter.name(), run, timeMs, memUsed);
    }
}
