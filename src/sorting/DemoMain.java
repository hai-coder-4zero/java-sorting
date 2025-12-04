package sorting;  // Nằm trong package sorting, cùng thư mục với các class khác

import java.io.File;
import java.util.Arrays;

/**
 * Lớp DemoMain là điểm khởi đầu của chương trình.
 * Dùng để thực nghiệm, so sánh hiệu năng giữa các thuật toán sắp xếp:
 * QuickSort, HeapSort (nội bộ) và ExternalMergeSort (ngoại bộ).
 */
public class DemoMain {

    public static void main(String[] args) throws Exception {

        // ====== 1️⃣ Khởi tạo logger để ghi kết quả vào file CSV ======
        CSVLogger logger = new CSVLogger("sorting_results.csv");

        // ====== 2️⃣ Tạo các thuật toán sắp xếp cần so sánh ======
        Sorter quick = new QuickSort();       // Sắp xếp nhanh (QuickSort)
        Sorter heap = new HeapSort();         // Sắp xếp vun đống (HeapSort)
        ExternalMergeSort external = new ExternalMergeSort(); // Sắp xếp ngoài bộ nhớ (External Merge Sort)

        // ====== 3️⃣ Các thông số thử nghiệm ======
        int[] sizes = {10000, 20000, 50000};             // Kích thước dữ liệu (số phần tử)
        String[] types = {"RANDOM", "SORTED", "REVERSED"}; // Dạng dữ liệu: ngẫu nhiên / tăng dần / giảm dần
        int runs = 2;                                    // Mỗi trường hợp chạy lại 2 lần để lấy trung bình

        // ====== 4️⃣ Vòng lặp chính: duyệt qua mọi kết hợp ======
        for (int size : sizes) {                 // Duyệt từng kích thước dữ liệu
            for (String type : types) {          // Duyệt từng loại dữ liệu
                for (int run = 1; run <= runs; run++) {  // Mỗi loại chạy nhiều lần

                    // 🔹 Sinh dữ liệu đầu vào tương ứng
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

                    // 🔹 Chạy QuickSort và HeapSort (nội bộ trong RAM)
                    measureAndLog(quick, data, logger, size, type, run);
                    measureAndLog(heap, data, logger, size, type, run);

                    // 🔹 Chạy ExternalMergeSort (sắp xếp ngoài bộ nhớ)
                    File in = File.createTempFile("ems_in_", ".txt");   // File tạm đầu vào
                    File out = File.createTempFile("ems_out_", ".txt"); // File tạm đầu ra
                    try {
                        // Ghi dữ liệu ra file tạm (để ExternalSort đọc)
                        DataGenerator.writeArrayToFile(data, in);

                        // Đo thời gian sắp xếp file
                        long t0 = System.nanoTime();
                        external.sortFile(in, out, 500_000); // Giới hạn 0.5 MB cho mỗi chunk
                        long t1 = System.nanoTime();

                        // Ghi kết quả vào file CSV
                        long timeMs = (t1 - t0) / 1_000_000;
                        logger.log(size, type, "ExternalMergeSort", run, timeMs, 0);

                    } finally {
                        // Xóa file tạm để giải phóng bộ nhớ đĩa
                        in.delete();
                        out.delete();
                    }
                }
            }
        }

        // ====== 5️⃣ Thông báo hoàn thành ======
        System.out.println("✅ Hoàn thành. Kết quả lưu tại: sorting_results.csv");
    }

    /**
     * Hàm phụ trợ: đo thời gian và bộ nhớ của một thuật toán sắp xếp nội bộ (RAM)
     *
     * @param sorter   thuật toán cần đo (QuickSort, HeapSort)
     * @param original mảng dữ liệu gốc (chưa sắp xếp)
     * @param logger   đối tượng ghi kết quả CSV
     * @param size     kích thước dữ liệu
     * @param type     loại dữ liệu (RANDOM, SORTED, REVERSED)
     * @param run      lần chạy thứ mấy
     */
    private static void measureAndLog(Sorter sorter, int[] original, CSVLogger logger, int size, String type, int run) {
        // Tạo bản sao của mảng gốc để đảm bảo mỗi thuật toán dùng cùng dữ liệu ban đầu
        int[] arr = Arrays.copyOf(original, original.length);

        // Ghi lại bộ nhớ sử dụng trước khi sắp xếp
        long memBefore = MemoryUtils.usedMemoryBytes();

        // Bắt đầu đo thời gian
        long t0 = System.nanoTime();
        sorter.sort(arr); // Thực hiện sắp xếp
        long t1 = System.nanoTime();

        // Ghi lại bộ nhớ sau khi sắp xếp
        long memAfter = MemoryUtils.usedMemoryBytes();

        // Tính toán thời gian chạy (ms) và bộ nhớ sử dụng (bytes)
        long timeMs = (t1 - t0) / 1_000_000;
        long memUsed = Math.max(0, memAfter - memBefore);

        // Ghi kết quả vào file CSV
        logger.log(size, type, sorter.name(), run, timeMs, memUsed);
    }
}
