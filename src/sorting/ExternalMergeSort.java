package sorting;

import java.io.*;
import java.util.*;

/**
 * External Merge Sort: sắp xếp file dữ liệu lớn vượt quá RAM
 * Dùng thuật toán Merge Sort nội bộ cho từng chunk nhỏ.
 */
public class ExternalMergeSort {

    private static final String TEMP_PREFIX = "ems_chunk_";
    private static final String TEMP_SUFFIX = ".tmp";

    private final MergeSorter internalSorter = new MergeSorter(); // dùng Merge Sort tự viết

    /**
     * Sắp xếp file đầu vào và ghi kết quả ra file đầu ra.
     * @param input file đầu vào (chứa danh sách số, mỗi dòng 1 số)
     * @param output file đầu ra (đã sắp xếp)
     * @param maxMemoryBytes giới hạn bộ nhớ sử dụng (ví dụ 500_000 bytes)
     */
    public void sortFile(File input, File output, long maxMemoryBytes) throws IOException {
        // Bước 1: Chia nhỏ file và sắp xếp từng phần
        List<File> chunks = createSortedChunks(input, maxMemoryBytes);

        // Bước 2: Gộp các file tạm đã sắp xếp
        mergeSortedFiles(chunks, output);

        // Bước 3: Xóa file tạm
        for (File f : chunks) f.delete();
    }

    /**
     * Đọc file đầu vào, chia thành các khối nhỏ vừa RAM, sắp xếp từng khối bằng Merge Sort.
     */
    private List<File> createSortedChunks(File input, long maxMemoryBytes) throws IOException {
        List<File> chunks = new ArrayList<>();
        long approxIntBytes = 16; // ước lượng bộ nhớ cho 1 số nguyên
        int maxInts = (int) Math.max(1, maxMemoryBytes / approxIntBytes);

        try (BufferedReader br = new BufferedReader(new FileReader(input))) {
            List<Integer> buffer = new ArrayList<>(Math.min(maxInts, 10000));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                buffer.add(Integer.parseInt(line.trim()));

                // Khi đầy bộ nhớ, sắp xếp và ghi ra file tạm
                if (buffer.size() >= maxInts) {
                    chunks.add(writeSortedChunk(buffer));
                    buffer.clear();
                }
            }

            // Sắp xếp phần cuối cùng còn lại
            if (!buffer.isEmpty()) {
                chunks.add(writeSortedChunk(buffer));
                buffer.clear();
            }
        }
        return chunks;
    }

    /**
     * Sắp xếp 1 khối dữ liệu nhỏ bằng Merge Sort và ghi ra file tạm.
     */
    private File writeSortedChunk(List<Integer> buffer) throws IOException {
        int[] arr = buffer.stream().mapToInt(Integer::intValue).toArray();
        internalSorter.sort(arr); // dùng MergeSort tự viết

        File tmp = File.createTempFile(TEMP_PREFIX, TEMP_SUFFIX);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tmp))) {
            for (int v : arr) {
                bw.write(Integer.toString(v));
                bw.newLine();
            }
        }
        return tmp;
    }

    /**
     * Gộp các file đã sắp xếp (k-way merge) thành 1 file đầu ra duy nhất.
     */
    private void mergeSortedFiles(List<File> chunks, File output) throws IOException {
        PriorityQueue<PQNode> pq = new PriorityQueue<>();
        List<BufferedReader> readers = new ArrayList<>(chunks.size());

        try {
            // Mở từng file chunk, đọc số đầu tiên
            for (int i = 0; i < chunks.size(); i++) {
                BufferedReader br = new BufferedReader(new FileReader(chunks.get(i)));
                readers.add(br);
                String line = br.readLine();
                if (line != null)
                    pq.add(new PQNode(Integer.parseInt(line.trim()), i));
            }

            // Mở file đầu ra và bắt đầu merge
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(output))) {
                while (!pq.isEmpty()) {
                    PQNode node = pq.poll();
                    bw.write(Integer.toString(node.value));
                    bw.newLine();

                    BufferedReader br = readers.get(node.sourceIndex);
                    String next = br.readLine();
                    if (next != null)
                        pq.add(new PQNode(Integer.parseInt(next.trim()), node.sourceIndex));
                }
            }
        } finally {
            for (BufferedReader r : readers) {
                try { if (r != null) r.close(); } catch (IOException ignored) {}
            }
        }
    }

    /**
     * Lớp phụ đại diện cho 1 phần tử trong hàng đợi ưu tiên (PriorityQueue)
     */
    private static class PQNode implements Comparable<PQNode> {
        int value;
        int sourceIndex;
        PQNode(int value, int sourceIndex) { this.value = value; this.sourceIndex = sourceIndex; }
        @Override public int compareTo(PQNode o) { return Integer.compare(this.value, o.value); }
    }

    /**
     * Lớp con MergeSorter: cài đặt thuật toán Merge Sort nội bộ.
     */
    private static class MergeSorter {
        public void sort(int[] arr) {
            if (arr == null || arr.length <= 1) return;
            mergeSort(arr, 0, arr.length - 1);
        }

        private void mergeSort(int[] arr, int left, int right) {
            if (left >= right) return;
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }

        private void merge(int[] arr, int left, int mid, int right) {
            int n1 = mid - left + 1;
            int n2 = right - mid;
            int[] L = new int[n1];
            int[] R = new int[n2];

            for (int i = 0; i < n1; i++) L[i] = arr[left + i];
            for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

            int i = 0, j = 0, k = left;
            while (i < n1 && j < n2) {
                if (L[i] <= R[j]) arr[k++] = L[i++];
                else arr[k++] = R[j++];
            }
            while (i < n1) arr[k++] = L[i++];
            while (j < n2) arr[k++] = R[j++];
        }
    }
}
