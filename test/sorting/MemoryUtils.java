package sorting;

public class MemoryUtils {

    public static long usedMemoryBytes() {
        Runtime rt = Runtime.getRuntime();
        return rt.totalMemory() - rt.freeMemory();
    }

    public static String humanReadable(long bytes) {
        double b = bytes;
        String[] units = {"B", "KB", "MB", "GB"};
        int idx = 0;

        while (b >= 1024 && idx < units.length - 1) {
            b /= 1024;
            idx++;
        }

        return String.format("%.2f %s", b, units[idx]);
    }
}
