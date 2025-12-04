package sorting;

/**
 * Lớp HeapSort cài đặt thuật toán sắp xếp vun đống (Heap Sort).
 * Thuật toán này biến mảng thành một cây heap (dạng mảng),
 * sau đó liên tục trích phần tử lớn nhất để đưa về cuối mảng.
 */
public class HeapSort implements Sorter {

    /**
     * Gọi phương thức heapSort() để sắp xếp mảng.
     */
    @Override
    public void sort(int[] arr) {
        heapSort(arr);
    }

    /**
     * Trả về tên của thuật toán (phục vụ ghi log).
     */
    @Override
    public String name() {
        return "HeapSort";
    }

    /**
     * Hàm chính của Heap Sort.
     * Gồm 2 giai đoạn:
     * 1️⃣ Xây dựng Max-Heap từ mảng đầu vào.
     * 2️⃣ Liên tục hoán đổi phần tử đầu (lớn nhất) với phần tử cuối chưa sắp xếp
     *     rồi gọi lại heapify để duy trì cấu trúc heap.
     */
    private void heapSort(int[] a) {
        int n = a.length;

        // ===== 1️⃣ Xây dựng Max-Heap =====
        // Bắt đầu từ nút cha cuối cùng (n/2 - 1) và heapify ngược lên đầu mảng
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(a, n, i);

        // ===== 2️⃣ Trích dần phần tử lớn nhất và đưa về cuối mảng =====
        for (int i = n - 1; i > 0; i--) {
            // Hoán đổi phần tử đầu (lớn nhất) với phần tử cuối cùng
            int tmp = a[0];
            a[0] = a[i];
            a[i] = tmp;

            // Gọi lại heapify trên phần còn lại (0 → i-1)
            heapify(a, i, 0);
        }
    }

    /**
     * Hàm heapify giúp duy trì tính chất Max-Heap cho cây con có gốc tại chỉ số i.
     * Giả sử rằng các cây con của i đã là heap hợp lệ.
     *
     * @param arr: mảng chứa dữ liệu
     * @param n: kích thước phần mảng hiện tại (vùng chưa sắp xếp)
     * @param i: chỉ số của nút gốc cần kiểm tra/điều chỉnh
     */
    private void heapify(int[] arr, int n, int i) {
        int largest = i;         // Giả sử gốc là lớn nhất
        int l = 2 * i + 1;       // Chỉ số con trái
        int r = 2 * i + 2;       // Chỉ số con phải

        // Nếu con trái lớn hơn gốc
        if (l < n && arr[l] > arr[largest])
            largest = l;

        // Nếu con phải lớn hơn gốc hiện tại
        if (r < n && arr[r] > arr[largest])
            largest = r;

        // Nếu phần tử lớn nhất không phải là gốc, hoán đổi và tiếp tục đệ quy
        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;

            // Gọi lại heapify cho cây con bị ảnh hưởng
            heapify(arr, n, largest);
        }
    }
}
