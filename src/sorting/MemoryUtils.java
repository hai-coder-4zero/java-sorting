package sorting;  // Lớp nằm trong package sorting

/**
 * Lớp MemoryUtils cung cấp các phương thức tiện ích để đo và hiển thị
 * lượng bộ nhớ mà chương trình Java đang sử dụng tại một thời điểm.
 */
public class MemoryUtils {

    /**
     * Đo lượng bộ nhớ hiện tại đang được sử dụng (tính bằng bytes).
     *
     * @return số byte bộ nhớ mà JVM đang sử dụng.
     */
    public static long usedMemoryBytes() {
        // Lấy đối tượng Runtime đại diện cho môi trường chạy của JVM
        Runtime rt = Runtime.getRuntime();

        // totalMemory(): tổng bộ nhớ JVM đã cấp phát
        // freeMemory(): lượng bộ nhớ còn trống trong phần đã cấp phát
        // -> Hiệu số là lượng bộ nhớ thực tế đang dùng
        return rt.totalMemory() - rt.freeMemory();
    }

    /**
     * Chuyển đổi giá trị bộ nhớ (bytes) sang dạng dễ đọc hơn:
     * ví dụ: 1024 -> "1.00 KB", 1048576 -> "1.00 MB"
     *
     * @param bytes: số byte bộ nhớ
     * @return chuỗi biểu diễn dạng người đọc được ("123.45 MB")
     */
    public static String humanReadable(long bytes) {
        double b = bytes;  // Chuyển sang double để chia lũy tiến
        String[] units = {"B", "KB", "MB", "GB"}; // Các đơn vị đo
        int idx = 0;

        // Chia dần cho 1024 cho đến khi giá trị < 1024
        while (b >= 1024 && idx < units.length - 1) {
            b /= 1024;
            idx++;
        }

        // Trả về chuỗi kết quả, làm tròn 2 chữ số thập phân
        return String.format("%.2f %s", b, units[idx]);
    }
}
