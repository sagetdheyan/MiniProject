package utils;
import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    public static String getData(int row, int cell) {
        String value = "";
        FileInputStream fis = null;
        XSSFWorkbook workbook = null;

        try {
            // Excel File Path
            fis = new FileInputStream("src/test/resources/testdata/TestData.xlsx");
            // Open Workbook
            workbook = new XSSFWorkbook(fis);
            // Open Sheet
            XSSFSheet sheet = workbook.getSheet("Sheet1");
            // Read Cell Value
            value = sheet.getRow(row).getCell(cell).getStringCellValue();
        }

        catch (Exception e) {
            System.out.println("Excel Read Error : "+ e.getMessage());
        }

        finally {
            try {
                // Close Workbook
                if (workbook != null) {
                    workbook.close();
                }
                // Close File
                if (fis != null) {
                    fis.close();
                }
            }
            catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        return value;
    }
}