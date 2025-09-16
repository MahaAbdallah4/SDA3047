package Tasks;

import Utilities.ExcelUtils;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.junit.jupiter.api.Test;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EarningsRankingSystem {
    @Test
    void writeExcelTest() throws IOException {

        // 1. Open workbook
        Workbook workbook = new ExcelUtils("src/test/resources/EarningsList.xlsx").getWorkbook();
        Sheet sheet = workbook.getSheet("Sheet1");

        // 2. Read all earnings into array
        int lastRow = sheet.getLastRowNum();
        double[] earnings = new double[lastRow];
        for (int i = 1; i <= lastRow; i++) {
            earnings[i - 1] = sheet.getRow(i).getCell(1).getNumericCellValue(); }

        // 3. Sort
        double[] sorted = earnings.clone();
        Arrays.sort(sorted);

        // 4. Write row numbers according to sorted order
        for (int i = 1; i <= lastRow; i++) {
            double value = sheet.getRow(i).getCell(1).getNumericCellValue();
            int rank = 0;
            for (int j = 0; j < sorted.length; j++) {
                if (sorted[j] == value) {
                    rank = j + 1;
                    break;
                }
            }
            sheet.getRow(i).createCell(2).setCellValue(rank);
        }

        // 5. Save file
        FileOutputStream fo = new FileOutputStream("src/test/resources/EarningsList.xlsx");
        workbook.write(fo);

        // 6. Assert Wednesday = 1
        int wednesdayRank = -1;
        for (int i = 1; i <= lastRow; i++) {
            if (sheet.getRow(i).getCell(0).getStringCellValue().equals("Wednesday")) {
                wednesdayRank = (int) sheet.getRow(i).getCell(2).getNumericCellValue();
            }
        }
        assertEquals(1, wednesdayRank);

        workbook.close();
        fo.close();
    }




}



