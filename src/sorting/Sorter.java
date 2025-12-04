package sorting;  // Đặt trong cùng package với các lớp sắp xếp khác

/**
 * Interface Sorter định nghĩa cấu trúc chung cho các thuật toán sắp xếp.
 * Mọi thuật toán sắp xếp (QuickSort, HeapSort, MergeSort, ...) đều phải
 * triển khai (implement) interface này để đảm bảo có cùng cách sử dụng.
 *
 * ➤ Lợi ích:
 *   - Dễ dàng hoán đổi hoặc so sánh giữa các thuật toán khác nhau.
 *   - Cho phép viết code tổng quát (ví dụ trong DemoMain.java).
 */
public interface Sorter {

    /**
     * Phương thức thực hiện sắp xếp.
     *
     * @param arr mảng số nguyên cần được sắp xếp.
     *            Thuật toán sẽ sắp xếp mảng này theo thứ tự tăng dần (in-place).
     */
    void sort(int[] arr);

    /**
     * Trả về tên của thuật toán sắp xếp.
     * Dùng để hiển thị hoặc ghi vào file kết quả CSV.
     *
     * @return tên thuật toán (ví dụ: "QuickSort", "HeapSort", "MergeSort").
     */
    String name();
}
