package sorting;  // Đặt lớp này trong package sorting, cùng thư mục với các lớp khác

// Import các thư viện cần thiết cho việc đọc/ghi file và lấy thời gian hệ thống
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Lớp CSVLogger dùng để ghi kết quả thực nghiệm (thời gian, bộ nhớ, thuật toán, ...)
 * vào file CSV (Comma-Separated Values).
 * File này có thể mở bằng Excel, VS Code, hoặc phân tích bằng Python.
 */
public class CSVLogger {

    // Biến đại diện cho file CSV sẽ được tạo và ghi log
    private final File file;

    /**
     * Hàm khởi tạo (constructor)
     * @param path: đường dẫn đến file CSV (ví dụ "sorting_results.csv")
     */
    public CSVLogger(String path) {
        this.file = new File(path); // Tạo đối tượng File trỏ đến vị trí được truyền vào

        // Nếu file chưa tồn tại, tạo file mới và ghi dòng tiêu đề (header)
        if (!file.exists()) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                // Ghi dòng tiêu đề cho file CSV
                bw.write("timestamp,dataSize,dataType,algorithm,runIndex,timeMs,memoryBytes");
                bw.newLine(); // Xuống dòng sau header
            } catch (IOException e) {
                // Nếu có lỗi khi tạo hoặc ghi file, ném ra lỗi runtime để chương trình dừng
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * Ghi 1 dòng dữ liệu kết quả vào file CSV.
     * Sử dụng synchronized để tránh xung đột nếu nhiều luồng ghi cùng lúc.
     *
     * @param dataSize: số lượng phần tử dữ liệu được sắp xếp
     * @param dataType: kiểu dữ liệu (RANDOM / SORTED / REVERSED)
     * @param algorithm: tên thuật toán sắp xếp (QuickSort, HeapSort, ExternalMergeSort, ...)
     * @param runIndex: lần chạy thứ mấy (1, 2, 3,...)
     * @param timeMs: thời gian chạy (tính bằng milliseconds)
     * @param memoryBytes: lượng bộ nhớ sử dụng (tính bằng bytes)
     */
    public synchronized void log(long dataSize, String dataType, String algorithm, int runIndex, long timeMs, long memoryBytes) {
        // Mở file trong chế độ "append" (ghi nối tiếp vào cuối file)
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {

            // Lấy thời gian hiện tại và định dạng theo chuẩn ISO (ví dụ: 2025-10-25T21:30:45)
            String ts = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);

            // Ghi 1 dòng dữ liệu vào file CSV (phân tách bằng dấu phẩy)
            bw.write(String.format("%s,%d,%s,%s,%d,%d,%d",
                    ts, dataSize, dataType, algorithm, runIndex, timeMs, memoryBytes));

            // Xuống dòng sau khi ghi xong
            bw.newLine();

        } catch (IOException e) {
            // Nếu xảy ra lỗi IO (ví dụ không thể mở file), in lỗi ra màn hình
            e.printStackTrace();
        }
    }

    /**
     * Trả về đối tượng File mà logger đang ghi vào
     * Giúp lớp khác (ví dụ DemoMain) có thể in đường dẫn file log ra màn hình
     */
    public File getFile() {
        return file;
    }
}
