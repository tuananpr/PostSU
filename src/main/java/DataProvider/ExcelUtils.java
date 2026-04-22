package DataProvider;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.util.*;

public class ExcelUtils {
    private static final String EXCEL_FILE_PATH = "src/main/resources/UI_ITAdmin_Data.xlsx";

    private static final DataFormatter FORMATTER = new DataFormatter();

    public static Map<String, String> getFilteredDataByColumns(
            String sheetName,
            String testRole,
            List<String> requiredColumns
    ) throws IOException {
        File file = new File(EXCEL_FILE_PATH);
        if (!file.exists()) {
            throw new IOException("Excel not found: " + EXCEL_FILE_PATH);
        }

        try (FileInputStream fis = new FileInputStream(file);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + sheetName);
            }

            Iterator<Row> rows = sheet.iterator();
            if (!rows.hasNext()) {
                throw new RuntimeException("Sheet " + sheetName + " is empty");
            }

            Row header = rows.next();
            Map<String, Integer> idx = new HashMap<>();
            for (int i = 0; i < header.getLastCellNum(); i++) {
                Cell c = header.getCell(i);
                if (c != null) {
                    String name = FORMATTER.formatCellValue(c).trim();
                    if (!name.isEmpty()) {
                        idx.put(name, i);
                    }
                }
            }

            for (String col : requiredColumns) {
                if (!idx.containsKey(col)) {
                    throw new RuntimeException("Column not found: " + col);
                }
            }

            Map<String, String> result = new LinkedHashMap<>();
            while (rows.hasNext()) {
                Row r = rows.next();
                Cell roleCell = r.getCell(0);
                String role = FORMATTER.formatCellValue(roleCell).trim();
                if (role.equalsIgnoreCase(testRole)) {
                    for (String col : requiredColumns) {
                        Cell cell = r.getCell(idx.get(col));
                        String value = FORMATTER.formatCellValue(cell).trim();
                        result.put(col, value);
                    }
                    break;
                }
            }

            if (result.isEmpty()) {
                throw new RuntimeException("No data for role: " + testRole);
            }
            return result;
        }
    }

    public static Object[][] getTableArray(String filePath, String sheetName) {
        List<Object[]> data = new ArrayList<>();
        DataFormatter formatter = new DataFormatter();

        try (FileInputStream fis = new FileInputStream(new File(filePath));
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + sheetName);
            }

            int numberOfColumns = sheet.getRow(0).getLastCellNum(); // Header row
            int numberOfRows = sheet.getPhysicalNumberOfRows();

            for (int i = 1; i < numberOfRows; i++) { // Start from row 1 (skip header)
                Row row = sheet.getRow(i);
                if (row == null) continue;

                String[] rowData = new String[numberOfColumns];
                boolean isEmptyRow = true;

                for (int j = 0; j < numberOfColumns; j++) {
                    Cell cell = row.getCell(j);
                    String cellValue = formatter.formatCellValue(cell).trim();
                    rowData[j] = cellValue;
                    if (!cellValue.isEmpty()) {
                        isEmptyRow = false;
                    }
                }

                if (!isEmptyRow) {
                    data.add(rowData);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to read Excel file: " + filePath, e);
        }

        Object[][] result = new Object[data.size()][];
        return data.toArray(result);
    }

}
