package com.selenium.automation.UseCase3.utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ExcelDataReader {

    // ══════════════════════════════════════════════════════
    // METHOD 1 — Returns data as Object[][]
    // Use when — you know exact column positions
    // ══════════════════════════════════════════════════════
    public static Object[][] getExcelData(String filePath,
                                           String sheetName) throws Exception {

        // Step 1 — Open the Excel file from given path
        // FileInputStream reads the file as a stream of bytes
        FileInputStream fis = new FileInputStream(filePath);

        // Step 2 — Load the workbook (entire Excel file)
        // XSSFWorkbook handles .xlsx format files
        Workbook workbook = new XSSFWorkbook(fis);

        // Step 3 — Open the specific sheet by name
        // Example — "Product_Details" sheet
        Sheet sheet = workbook.getSheet(sheetName);

        // Step 4 — Count total rows excluding header row
        // getLastRowNum() returns last row index (0 based)
        // Example — if 7 rows total, returns 6
        int totalRows = sheet.getLastRowNum();

        // Step 5 — Count total columns from header row
        // getRow(0) gets first row (header row)
        // getLastCellNum() returns total number of columns
        int totalCols = sheet.getRow(0).getLastCellNum();

        // Step 6 — Create 2D array to store data
        // totalRows — we exclude header so no +1
        // totalCols — one slot per column
        Object[][] data = new Object[totalRows][totalCols];

        // Step 7 — Loop through each row starting from row 1
        // We start from 1 to skip header row (row 0)
        for (int i = 1; i <= totalRows; i++) {

            // Get current row
            Row row = sheet.getRow(i);

            // Step 8 — Loop through each column in current row
            for (int j = 0; j < totalCols; j++) {

                // Get current cell
                Cell cell = row.getCell(j);

                // Step 9 — Handle empty cell
                if (cell == null) {
                    data[i-1][j] = "";

                } else {
                    // Step 10 — Read cell value based on its type
                    // Excel cells can be String, Number, Boolean etc
                    switch (cell.getCellType()) {

                        case STRING:
                            // Read text value — Example "T-Shirt"
                            data[i-1][j] = cell.getStringCellValue();
                            break;

                        case NUMERIC:
                            // Read number value — Example 2, 3, 1
                            // Cast to int to remove decimal point
                            data[i-1][j] = (int) cell.getNumericCellValue();
                            break;

                        case BOOLEAN:
                            // Read boolean value — Example true, false
                            data[i-1][j] = cell.getBooleanCellValue();
                            break;

                        default:
                            // For any other type store empty string
                            data[i-1][j] = "";
                    }
                }
            }
        }

        // Step 11 — Close workbook and file stream
        // Important to avoid memory leaks
        workbook.close();
        fis.close();

        // Step 12 — Return 2D array to DataProvider
        return data;
    }


    // ══════════════════════════════════════════════════════
    // METHOD 2 — Returns data as HashMap
    // Use when — you want to access data by column name
    // Example — map.get("ProductName") instead of data[0]
    // ══════════════════════════════════════════════════════
    public static Object[][] getExcelDataAsMap(String filePath,
                                                String sheetName) throws Exception {

        // Step 1 — Open the Excel file from given path
        FileInputStream fis = new FileInputStream(filePath);

        // Step 2 — Load the workbook
        Workbook workbook = new XSSFWorkbook(fis);

        // Step 3 — Open the specific sheet by name
        Sheet sheet = workbook.getSheet(sheetName);

        // Step 4 — Count total rows and columns
        int totalRows = sheet.getLastRowNum();
        int totalCols = sheet.getRow(0).getLastCellNum();

        // Step 5 — Read header row to get column names
        // Row 0 is always the header row
        // Example — ["Product Name", "Type", "Quantity"]
        Row headerRow = sheet.getRow(0);
        List<String> headers = new ArrayList<>();

        for (int j = 0; j < totalCols; j++) {
            // Store each header column name in list
            headers.add(headerRow.getCell(j).getStringCellValue());
        }
        // headers list is now →
        // ["Product Name", "Type", "Quantity"]

        // Step 6 — Create 2D array with 1 column only
        // Each row will contain ONE HashMap object
        // That HashMap will hold all column data for that row
        Object[][] data = new Object[totalRows][1];

        // Step 7 — Loop through each data row
        // Start from 1 to skip header row
        for (int i = 1; i <= totalRows; i++) {

            Row row = sheet.getRow(i);

            // Step 8 — Create a new HashMap for each row
            // Key   = column header name (String)
            // Value = cell value (Object)
            HashMap<String, Object> map = new HashMap<>();

            // Step 9 — Loop through each column
            for (int j = 0; j < totalCols; j++) {

                Cell cell = row.getCell(j);

                // Get column header name as key
                // Example — "Product Name", "Type", "Quantity"
                String key = headers.get(j);

                // Step 10 — Read cell and put into HashMap
                if (cell == null) {
                    // Empty cell — store empty string
                    map.put(key, "");

                } else {
                    switch (cell.getCellType()) {

                        case STRING:
                            // Example — map.put("Product Name", "T-Shirt")
                            map.put(key, cell.getStringCellValue());
                            break;

                        case NUMERIC:
                            // Example — map.put("Quantity", 2)
                            map.put(key, (int) cell.getNumericCellValue());
                            break;

                        case BOOLEAN:
                            // Example — map.put("Expected", true)
                            map.put(key, cell.getBooleanCellValue());
                            break;

                        default:
                            map.put(key, "");
                    }
                }
            }

            // Step 11 — Store the entire HashMap in data array
            // Each row = one HashMap containing all column values
            // Example —
            // data[0][0] = {Product Name=T-Shirt, Type=valid, Quantity=2}
            // data[1][0] = {Product Name=Jeans,   Type=valid, Quantity=3}
            data[i-1][0] = map;
        }

        // Step 12 — Close workbook and file stream
        workbook.close();
        fis.close();

        // Step 13 — Return data to DataProvider
        return data;
    }
}