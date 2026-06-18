package TestNG;
import org.apache.poi.ss.usermodel.*;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ExcelImporTutorial {
    public static Object[][] getExcelData(String filePath, String sheetName) throws IOException {
        FileInputStream file = new FileInputStream(new File(filePath));
        Workbook workbook = WorkbookFactory.create(file);
        Sheet sheet = workbook.getSheet(sheetName);
        int rowCount = sheet.getPhysicalNumberOfRows();
        int colCount = sheet.getRow(0).getPhysicalNumberOfCells();
        Object[][] data = new Object[rowCount - 1][colCount]; // To ignore the header row

        for (int i = 1; i < rowCount; i++) { // Start from 1 to skip the header row
            for (int j = 0; j < colCount; j++) {
                data[i - 1][j] = sheet.getRow(i).getCell(j).toString();
            }
        }
        workbook.close();
        return data;
    }
    @DataProvider(name = "excelData")
    public Object[][] getData() throws Exception {

        // ✅ FILE PATH HERE
        String path = "src/test/java/Utils/ExcelTutorial.xlsx";
        return ExcelImporTutorial.getExcelData(path, "Sheet1");
    }
    @Test(dataProvider = "excelData")
    public void testData(String col1, String col2) {
        System.out.println("Value1: " + col1 + " | Value2: " + col2);
    }
}