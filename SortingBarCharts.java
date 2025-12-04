import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xddf.usermodel.*;
import org.apache.poi.xddf.usermodel.chart.*;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class SortingBarCharts {
    public static void main(String[] args) {
        String inputCsv = "sorting_results.csv";
        String outputExcel = "sorting_results_bar_charts.xlsx";

        try {
            // 1️⃣ Đọc dữ liệu CSV
            List<Record> records = readCsv(inputCsv);

            // 2️⃣ Gom nhóm theo dataSize
            Map<Integer, List<Record>> groupedBySize = records.stream()
                    .collect(Collectors.groupingBy(r -> r.dataSize));

            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("Sorting Charts");

            int currentRow = 0;

            // 3️⃣ Ghi tiêu đề
            Row header = sheet.createRow(currentRow++);
            header.createCell(0).setCellValue("DataSize");
            header.createCell(1).setCellValue("Algorithm");
            header.createCell(2).setCellValue("Avg Time (ms)");

            // 4️⃣ Duyệt từng dataSize, tính trung bình timeMs cho mỗi thuật toán
            for (Map.Entry<Integer, List<Record>> entry : groupedBySize.entrySet()) {
                int dataSize = entry.getKey();
                Map<String, Double> avgTimes = entry.getValue().stream()
                        .collect(Collectors.groupingBy(r -> r.algorithm,
                                Collectors.averagingDouble(r -> r.timeMs)));

                // Ghi dữ liệu vào sheet
                int startRow = currentRow;
                for (Map.Entry<String, Double> algoEntry : avgTimes.entrySet()) {
                    Row row = sheet.createRow(currentRow++);
                    row.createCell(0).setCellValue(dataSize);
                    row.createCell(1).setCellValue(algoEntry.getKey());
                    row.createCell(2).setCellValue(algoEntry.getValue());
                }

                int endRow = currentRow - 1;

                // 5️⃣ Tạo biểu đồ cột cho dataSize hiện tại
                XSSFDrawing drawing = sheet.createDrawingPatriarch();
                XSSFClientAnchor anchor = drawing.createAnchor(0, 0, 0, 0, 5, startRow, 10, startRow + 15);
                XSSFChart chart = drawing.createChart(anchor);
                chart.setTitleText("Average Time (ms) - DataSize " + dataSize);
                chart.setTitleOverlay(false);

                XDDFChartLegend legend = chart.getOrAddLegend();
                legend.setPosition(LegendPosition.BOTTOM);

                XDDFCategoryAxis bottomAxis = chart.createCategoryAxis(AxisPosition.BOTTOM);
                bottomAxis.setTitle("Algorithm");
                XDDFValueAxis leftAxis = chart.createValueAxis(AxisPosition.LEFT);
                leftAxis.setTitle("Time (ms)");

                XDDFDataSource<String> categories = XDDFDataSourcesFactory.fromStringCellRange(
                        sheet, new CellRangeAddress(startRow, endRow, 1, 1));
                XDDFNumericalDataSource<Double> values = XDDFDataSourcesFactory.fromNumericCellRange(
                        sheet, new CellRangeAddress(startRow, endRow, 2, 2));

                XDDFChartData data = chart.createData(ChartTypes.COLUMN, bottomAxis, leftAxis);
                XDDFChartData.Series series = data.addSeries(categories, values);
                series.setTitle("Average Time (ms)", null);
                chart.plot(data);

                currentRow += 20; // cách biểu đồ tiếp theo
            }

            // 6️⃣ Ghi file Excel
            try (FileOutputStream fileOut = new FileOutputStream(outputExcel)) {
                workbook.write(fileOut);
                System.out.println("✅ Xuất file Excel thành công: " + outputExcel);
            }
            workbook.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Hàm đọc CSV
    private static List<Record> readCsv(String path) throws IOException {
        List<Record> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            br.readLine(); // bỏ dòng header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 7) continue;
                int dataSize = Integer.parseInt(parts[1].trim());
                String algorithm = parts[3].trim();
                double timeMs = Double.parseDouble(parts[5].trim());
                list.add(new Record(dataSize, algorithm, timeMs));
            }
        }
        return list;
    }

    // ✅ Lớp record dữ liệu
    static class Record {
        int dataSize;
        String algorithm;
        double timeMs;

        Record(int dataSize, String algorithm, double timeMs) {
            this.dataSize = dataSize;
            this.algorithm = algorithm;
            this.timeMs = timeMs;
        }
    }
}
