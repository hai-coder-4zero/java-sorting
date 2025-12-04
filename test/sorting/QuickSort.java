package sorting;

public class QuickSort implements Sorter {

    @Override
    public void sort(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }

    @Override
    public String name() {
        return "QuickSort";
    }

    private void quickSort(int[] a, int lo, int hi) {
        if (lo >= hi) return;

        int p = partition(a, lo, hi);
        quickSort(a, lo, p - 1);
        quickSort(a, p + 1, hi);
    }

    private int partition(int[] a, int lo, int hi) {
        int pivotIndex = lo + (int)(Math.random() * (hi - lo + 1));
        swap(a, pivotIndex, hi);

        int pivot = a[hi];
        int i = lo - 1;

        for (int j = lo; j < hi; j++) {
            if (a[j] < pivot) {
                i++;
                swap(a, i, j);
            }
        }

        swap(a, i + 1, hi);
        return i + 1;
    }

    private void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
