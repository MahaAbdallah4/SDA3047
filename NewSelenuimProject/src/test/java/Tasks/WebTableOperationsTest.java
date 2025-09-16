package Tasks;

import Utilities.TestBase;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class WebTableOperationsTest  extends TestBase {


    @Test
    public void webTableOperationsTest() throws Exception {

        // Step 1: Navigate to web table page
        driver.get("https://claruswaysda.github.io/addRecordWebTable.html");

        // Step 2: Add three new records with test data
        for (int i = 1; i <= 3; i++) {
            driver.findElement(By.id("nameInput")).sendKeys("TestName" + i);
            driver.findElement(By.id("ageInput")).sendKeys(String.valueOf(20 + i));

            Select countrySelect = new Select(driver.findElement(By.id("countrySelect")));
            switch (i) {
                case 1 -> countrySelect.selectByVisibleText("USA");
                case 2 -> countrySelect.selectByVisibleText("UK");
                case 3 -> countrySelect.selectByVisibleText("Canada");
            }

            driver.findElement(By.cssSelector("button[onclick='addRecord()']")).click();
            Thread.sleep(500); // wait for record to be added
        }

        // Step 3: Locate and edit the 5th record in the table
        List<WebElement> tableRows = driver.findElements(By.cssSelector("#tableBody tr"));
        if (tableRows.size() >= 5) {
            WebElement fifthRow = tableRows.get(4);
            WebElement editButton = fifthRow.findElement(By.cssSelector("button.edit-button"));
            editButton.click();
            Thread.sleep(500);

            // Update all fields
            WebElement nameInput = driver.findElement(By.id("nameInput"));
            nameInput.clear();
            nameInput.sendKeys("EditedName");

            WebElement ageInput = driver.findElement(By.id("ageInput"));
            ageInput.clear();
            ageInput.sendKeys("30");

            Select countrySelect = new Select(driver.findElement(By.id("countrySelect")));
            countrySelect.selectByVisibleText("Germany");

            driver.findElement(By.cssSelector("button[onclick='addRecord()']")).click();
            Thread.sleep(500);
        } else {
            System.out.println("Less than 5 records; cannot edit 5th row.");
        }

        // Step 4: Delete the 1st record from the table
        tableRows = driver.findElements(By.cssSelector("#tableBody tr"));
        if (!tableRows.isEmpty()) {
            WebElement firstRow = tableRows.get(0);
            WebElement deleteBtn = firstRow.findElement(By.cssSelector("button.delete-button"));
            deleteBtn.click();
            Thread.sleep(500);
        }
          // Step 5: Verify all operations
           tableRows = driver.findElements(By.cssSelector("#tableBody tr"));

        boolean fifthEdited = tableRows.stream() .anyMatch(row -> row.getText().contains("EditedName"));
        boolean firstDeleted = !tableRows.get(0).getText().contains("TestName1");


        assertTrue(fifthEdited, "Edited record was not found in the table");
       assertTrue(firstDeleted, "1st record was not deleted correctly");


       takeFullPageScreenshot();



    }}