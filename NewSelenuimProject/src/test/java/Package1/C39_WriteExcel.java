package Package1;

import org.apache.poi.ss.usermodel.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;


public class C39_WriteExcel {
    /*
Given: Save StudentScores.xlsx file into your project

When: In the grade column, write the letter grades (A, B, C, D, F) based on the score ranges:
A: 90-100
B: 80-89
C: 70-79
D: 60-69
F: below 60

Then: Assert that the grade of "Alice" is "A"
     */

    @Test
    void writeExcelTest() throws IOException {
        // 1. Open workbook
        FileInputStream fis = new FileInputStream("src/test/resources/StudentScores.xlsx");
        Workbook workbook = WorkbookFactory.create(fis);
        fis.close();

        Sheet sheet = workbook.getSheetAt(0);


        Row headerRow = sheet.getRow(0);
        headerRow.createCell(2).setCellValue("Grade");


        int lastRow = sheet.getLastRowNum();
        for (int i = 1; i <= lastRow; i++) {
            Row row = sheet.getRow(i);
            Cell scoreCell = row.getCell(1);
            double score = scoreCell.getNumericCellValue();

            String grade;
            if (score >= 90) grade = "A";
            else if (score >= 80) grade = "B";
            else if (score >= 70) grade = "C";
            else if (score >= 60) grade = "D";
            else grade = "F";

            row.createCell(2).setCellValue(grade);
        }


        FileOutputStream fos = new FileOutputStream("src/test/resources/StudentScores.xlsx");
        workbook.write(fos);
        fos.close();
        workbook.close();


        FileInputStream fis2 = new FileInputStream("src/test/resources/StudentScores.xlsx");
        Workbook wb2 = WorkbookFactory.create(fis2);
        fis2.close();
        Sheet sheet2 = wb2.getSheetAt(0);

        for (int i = 1; i <= sheet2.getLastRowNum(); i++) {
            Row row = sheet2.getRow(i);
            String name = row.getCell(0).toString();
            if (name.equalsIgnoreCase("Alice")) {
                String grade = row.getCell(2).toString();
                Assertions.assertEquals("A", grade, " Alice's grade is not A!");
                System.out.println("Alice's grade is A");
                break;
            }
        }
        wb2.close();
    }

}



