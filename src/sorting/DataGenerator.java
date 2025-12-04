package sorting;  // Thuộc cùng package với các class khác (DemoMain, Sorter, ...)

import java.io.*;
import java.util.*;

/**
 * Lớp DataGenerator dùng để tạo dữ liệu mẫu cho các thuật toán sắp xếp.
 * Bao gồm: mảng ngẫu nhiên, mảng tăng dần, mảng giảm dần và hàm ghi mảng ra file.
 */
public class DataGenerator {

    /**
     * Sinh mảng ngẫu nhiên có n phần tử.
     * @param n: số lượng phần tử của mảng
     * @param bound: giá trị ngẫu nhiên tối đa (các giá trị từ 0 đến bound-1)
     * @return mảng int[] chứa các số ngẫu nhiên
     */
    public static int[] randomArray(int n, int bound) {
        Random r = new Random(12345);  // Khởi tạo bộ sinh số ngẫu nhiên với seed cố định để kết quả tái lập được
        int[] a = new int[n];          // Tạo mảng có n phần tử
        for (int i = 0; i < n; i++) 
            a[i] = r.nextInt(bound);   // Gán mỗi phần tử giá trị ngẫu nhiên trong khoảng [0, bound)
        return a;
    }

    /**
     * Sinh mảng đã sắp xếp tăng dần (0, 1, 2, ..., n-1)
     * @param n: số phần tử
     * @return mảng tăng dần
     */
    public static int[] sortedArray(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) 
            a[i] = i;  // phần tử thứ i có giá trị bằng i
        return a;
    }

    /**
     * Sinh mảng giảm dần (n, n-1, ..., 1)
     * @param n: số phần tử
     * @return mảng giảm dần
     */
    public static int[] reversedArray(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) 
            a[i] = n - i;  // phần tử đầu tiên là n, sau đó giảm dần
        return a;
    }

    /**
     * Ghi mảng số nguyên ra file văn bản.
     * Mỗi dòng trong file chứa 1 số, dùng cho ExternalMergeSort (đọc dữ liệu từ file).
     *
     * @param arr: mảng cần ghi
     * @param out: file đầu ra
     * @throws IOException nếu có lỗi khi ghi file
     */
    public static void writeArrayToFile(int[] arr, File out) throws IOException {
        // try-with-resources: tự động đóng luồng sau khi ghi xong
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(out))) {
            for (int v : arr) {
                bw.write(Integer.toString(v)); // Ghi từng số dưới dạng chuỗi
                bw.newLine();                  // Xuống dòng sau mỗi số
            }
        }
    }
}
