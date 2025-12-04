package sorting;

import java.io.*;
import java.util.*;

public class DataGenerator {

    public static int[] randomArray(int n, int bound) {
        Random r = new Random(12345);
        int[] a = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = r.nextInt(bound);
        return a;
    }

    public static int[] sortedArray(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = i;
        return a;
    }

    public static int[] reversedArray(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = n - i;
        return a;
    }

    public static void writeArrayToFile(int[] arr, File out) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(out))) {
            for (int v : arr) {
                bw.write(Integer.toString(v));
                bw.newLine();
            }
        }
    }
}
