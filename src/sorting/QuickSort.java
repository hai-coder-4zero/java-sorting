package sorting;

/**
 * Lớp QuickSort cài đặt thuật toán sắp xếp nhanh (Quick Sort).
 * Thuật toán hoạt động theo nguyên tắc "chia để trị":
 *  - Chọn 1 phần tử làm chốt (pivot)
 *  - Chia mảng thành 2 phần: nhỏ hơn pivot và lớn hơn pivot
 *  - Gọi đệ quy để sắp xếp hai phần con.
 */
public class QuickSort implements Sorter {

    /**
     * Phương thức chính để sắp xếp mảng.
     * Gọi hàm quickSort đệ quy từ chỉ số 0 → n-1.
     */
    @Override
    public void sort(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }

    /**
     * Trả về tên thuật toán (dùng khi ghi kết quả CSV).
     */
    @Override
    public String name() {
        return "QuickSort";
    }

    /**
     * Hàm quickSort() – thực hiện chia và sắp xếp đệ quy.
     * @param a  Mảng cần sắp xếp
     * @param lo Vị trí bắt đầu của đoạn
     * @param hi Vị trí kết thúc của đoạn
     */
    private void quickSort(int[] a, int lo, int hi) {
        // Điều kiện dừng: đoạn chỉ còn 1 phần tử hoặc rỗng
        if (lo >= hi) return;

        // Phân hoạch mảng và lấy chỉ số pivot đã đặt đúng vị trí
        int p = partition(a, lo, hi);

        // Gọi đệ quy cho hai nửa hai bên pivot
        quickSort(a, lo, p - 1);  // Bên trái (nhỏ hơn pivot)
        quickSort(a, p + 1, hi);  // Bên phải (lớn hơn pivot)
    }

    /**
     * Hàm partition() – phân hoạch mảng dựa trên pivot.
     * Sau khi thực hiện, pivot sẽ ở đúng vị trí trong mảng đã sắp xếp.
     *
     * @param a  Mảng cần phân hoạch
     * @param lo Chỉ số bắt đầu
     * @param hi Chỉ số kết thúc (pivot nằm ở đây)
     * @return Chỉ số mới của pivot sau khi phân hoạch
     */
    private int partition(int[] a, int lo, int hi) {
        // Chọn pivot ngẫu nhiên để tránh worst case
        int pivotIndex = lo + (int)(Math.random() * (hi - lo + 1));
        swap(a, pivotIndex, hi);
        
        int pivot = a[hi];   // Chọn phần tử cuối làm pivot
        int i = lo - 1;      // Con trỏ cho vùng nhỏ hơn pivot

        // Duyệt các phần tử từ lo đến hi-1
        for (int j = lo; j < hi; j++) {
            // Nếu phần tử nhỏ hơn pivot → đưa sang trái
            if (a[j] < pivot) {
                i++;
                swap(a, i, j);
            }
        }

        // Đưa pivot về đúng vị trí (ngay sau vùng nhỏ hơn nó)
        swap(a, i + 1, hi);
        return i + 1; // Trả về vị trí của pivot
    }

    /**
     * Hoán đổi hai phần tử trong mảng.
     */
    private void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
