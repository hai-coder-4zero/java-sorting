package sorting;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CSVLogger {

    private final File file;

    public CSVLogger(String path) {
        this.file = new File(path);

        if (!file.exists()) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                bw.write("timestamp,dataSize,dataType,algorithm,runIndex,timeMs,memoryBytes");
                bw.newLine();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public synchronized void log(long dataSize, String dataType, String algorithm, int runIndex, long timeMs, long memoryBytes) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
            String ts = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            bw.write(String.format("%s,%d,%s,%s,%d,%d,%d",
                    ts, dataSize, dataType, algorithm, runIndex, timeMs, memoryBytes));
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public File getFile() {
        return file;
    }
}
