package utilities;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.IOException;


public class ExcelReaders {

    private Workbook workbook;
    private Sheet sheet;

    public ExcelReaders(String filePath, String sheetName) throws IOException {
        // 1. CLOSE THE FILE: try-with-resources closes 'fis' automatically
        // after the workbook is created.
        try (FileInputStream fis = new FileInputStream(filePath)) {
            this.workbook = WorkbookFactory.create(fis);
            this.sheet = workbook.getSheet(sheetName);
        }
    }

    // Method to get Row Count
    public int getRowCount() {
        return sheet.getLastRowNum(); // Returns index of last row
    }

    // Method to get Cell Count
    public int getCellCount(int rowNum) {
        return sheet.getRow(rowNum).getLastCellNum();
    }

    // Method to get specific Cell Data as Object
    public Object getCellData(int rowNum, int colNum) {
        Row row = sheet.getRow(rowNum);
        if (row == null) return ""; // Returns empty string if row is null

        Cell cell = row.getCell(colNum);
        if (cell == null) return ""; // Returns empty string if cell is null

        DataFormatter formatter = new DataFormatter();
        // Returns the cell content as a String, wrapped in an Object
        return (Object) formatter.formatCellValue(cell);
    }

    // THE MAIN METHOD: Reads all data at once
    public Object[][] getAllData() {
        int totalRows = getRowCount();
        int totalCols = getCellCount(0);

        // Initialize the 2D array (Rows x Columns)
        // We use totalRows (not +1) if we want to skip the header row
        Object[][] data = new Object[totalRows][totalCols];
        try {
            for (int i = 1; i <= totalRows; i++) {
                for (int j = 0; j < totalCols; j++) {
                    data[i - 1][j] = getCellData(i, j);
                }
            }
        } finally {
            // 2. CLOSE THE WORKBOOK: Releases memory and system handles.
            try {
                if (workbook != null) {
                    workbook.close();
                }
            } catch (IOException e) {
                System.err.println("Workbook close error: " + e.getMessage());
            }
        }
        return data;
    }

    public Object[] getSingleColValue(int colNum) throws IOException {
        int totalRows = getRowCount();
        // We create an array with 'totalRows' rows and '1' column
        Object[] data = new Object[totalRows];
        try {
            for (int i = 1; i <= totalRows; i++) {
                // We only grab Column 1 (Username)
                data[i - 1] = getCellData(i, colNum);
            }
        } finally {
            // ALWAYS close the workbook to release memory and file locks
            try {
                if (workbook != null) {
                    workbook.close();
                }
            } catch (IOException e) {
                System.err.println("Error closing workbook in getColumnData: " + e.getMessage());
            }
        }

        // Note: Since getAllData closes the workbook, and we aren't calling it here,
        // we should manually close the workbook if we want to be safe.
        return data;
    }
}
