package DataProvider;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class ExcelDataProvider {

    private static final String DEFAULT_EXCEL_FILE = "Data.xlsx";
    private static final String EXCEL_FOLDER_PATH = "src/main/resources/";

    public static Map<String, String> getFilteredDataByColumns(String sheetName, String test, List<String> requiredColumns) throws IOException {
        return getFilteredDataByColumns(DEFAULT_EXCEL_FILE, sheetName, test, requiredColumns);
    }

    public static Map<String, String> getFilteredDataByColumns(String fileName, String sheetName, String test, List<String> requiredColumns) throws IOException {
        File file = new File(EXCEL_FOLDER_PATH + fileName);
        if (!file.exists()) {
            throw new IOException("Excel file not found: " + file.getAbsolutePath());
        }

        try (FileInputStream fileInputStream = new FileInputStream(file);
             Workbook workbook = new XSSFWorkbook(fileInputStream)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + sheetName);
            }

            Iterator<Row> rowIterator = sheet.iterator();
            if (!rowIterator.hasNext()) {
                throw new RuntimeException("Sheet " + sheetName + " has no data!");
            }

            Row headerRow = rowIterator.next();
            Map<String, Integer> columnIndexMap = new HashMap<>();
            for (int i = 0; i < headerRow.getLastCellNum(); i++) {
                String columnName = getCellValue(headerRow.getCell(i)).trim();
                if (!columnName.isEmpty()) {
                    columnIndexMap.put(columnName, i);
                }
            }

            for (String column : requiredColumns) {
                if (!columnIndexMap.containsKey(column)) {
                    throw new RuntimeException("Column not found: " + column);
                }
            }

            Map<String, String> rowData = new LinkedHashMap<>();
            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                String role = getCellValue(row.getCell(0)).trim();

                if (role.equalsIgnoreCase(test)) {
                    for (String column : requiredColumns) {
                        int colIndex = columnIndexMap.get(column);
                        rowData.put(column, getCellValue(row.getCell(colIndex)));
                    }
                    break;
                }
            }

            if (rowData.isEmpty()) {
                throw new RuntimeException("No matching data found for role: " + test);
            }

            return rowData;
        }
    }

    private static String getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }

        DataFormatter formatter = new DataFormatter();

        if (cell.getCellType() == CellType.FORMULA) {
            CellType resultType = cell.getCachedFormulaResultType();
            switch (resultType) {
                case NUMERIC:
                    if (DateUtil.isCellDateFormatted(cell)) {
                        return formatter.formatCellValue(cell).trim();
                    }
                    double d = cell.getNumericCellValue();
                    return (d == Math.floor(d)) ? String.valueOf((long) d) : String.valueOf(d);

                case STRING:
                    return cell.getStringCellValue().trim();

                case BOOLEAN:
                    return String.valueOf(cell.getBooleanCellValue());

                case BLANK:
                    return "";

                default:
                    return formatter.formatCellValue(cell).trim();
            }
        }

        return formatter.formatCellValue(cell).trim();
    }

    public static Integer parseIntegerAllowEmpty(String value) {
        if (value == null || value.trim().isEmpty() || value.equalsIgnoreCase("null")) {
            return null;
        }
        return Integer.valueOf(value.trim());
    }

    public static Object[][] convertToDataProvider(Map<String, String> map) {
        Object[][] data = new Object[1][map.size()];
        int i = 0;

        for (String val : map.values()) {
            String trimmedVal = (val != null) ? val.trim() : null;

            if (trimmedVal == null || trimmedVal.equalsIgnoreCase("null")) {
                data[0][i++] = null;

            } else if (trimmedVal.isEmpty()) {
                data[0][i++] = "";

            } else if (isBoolean(trimmedVal)) {
                data[0][i++] = Boolean.valueOf(trimmedVal);

            } else if (isInteger(trimmedVal)) {
                try {
                    data[0][i++] = Integer.valueOf(trimmedVal);
                } catch (NumberFormatException e) {
                    data[0][i++] = trimmedVal;
                }

            } else {
                data[0][i++] = trimmedVal;
            }
        }

        return data;
    }

    private static boolean isInteger(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static boolean isBoolean(String s) {
        return s.equalsIgnoreCase("true") || s.equalsIgnoreCase("false");
    }
}
