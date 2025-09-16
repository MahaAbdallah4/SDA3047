package Package1;

import com.github.javafaker.Faker;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;

public class C46WriteExcelFirstnameLastname {

    //Create Firstname and Lastname Columns and write names in a new sheet

    @Test
    public void excelTest() throws IOException {

        // Create new workbook
        Workbook workbook = WorkbookFactory.create(true);


        //Create a new sheet
        Sheet sheet = workbook.createSheet("FistNameLastName");


        //Create Firstname and Lastname Columns
        sheet.createRow(0).createCell(0).setCellValue("FIRST NAME");
        sheet.getRow(0).createCell(1).setCellValue("LAST NAME");


        //Fill some rows
        sheet.createRow(1).createCell(0).setCellValue("John");
        sheet.getRow(1).createCell(1).setCellValue("doe");

        String[][] employees = {

                {"Marry", " Joe"},
                {"Tom", "Hanks"},
                {"Tom", "Sawyer"}

        };

        for (String[] employee : employees) {
            sheet.createRow(sheet.getLastRowNum() + 1).createCell(0).setCellValue(employee[0]);
            sheet.getRow(sheet.getLastRowNum()).createCell(1).setCellValue(employee[1]);
        }
        AddNewEmp(sheet, "Maha", "abdallah");

        FileOutputStream fos = new FileOutputStream(Path.of(".", "files", "Employees.xlsx").toFile());
    }
    private void AddNewEmp(Sheet sheet, String name, String lastname) {
        sheet.createRow(sheet.getLastRowNum()+1).createCell(0).setCellValue(name);
        sheet.getRow(sheet.getLastRowNum()).createCell(1).setCellValue(lastname);


    }
}

