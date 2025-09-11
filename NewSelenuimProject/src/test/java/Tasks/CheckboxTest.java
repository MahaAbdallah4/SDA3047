package Tasks;
import Utilities.TestBase;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class CheckboxTest extends TestBase {

    String URL = "https://the-internet.herokuapp.com/checkboxes";

    @Test

        void handleCheckboxes() throws InterruptedException {
           driver.get(URL);
            Thread.sleep(3000);

            // Locate the checkboxes
            WebElement checkbox1 = driver.findElement(By.xpath("//form[@id='checkboxes']/input[1]"));
            WebElement checkbox2 = driver.findElement(By.xpath("//form[@id='checkboxes']/input[2]"));

            // Check and select checkbox 1
            if (!checkbox1.isSelected()) {
                checkbox1.click();
                System.out.println("Checkbox 1 was not selected. Now selected.");
            } else {
                System.out.println("Checkbox 1 was already selected.");
            }

            // Check and select checkbox 2
            if (!checkbox2.isSelected()) {
                checkbox2.click();
                System.out.println("Checkbox 2 was not selected. Now selected.");
            } else {
                System.out.println("Checkbox 2 was already selected.");
            }

            // Verify both checkboxes are selected
            assertTrue(checkbox1.isSelected(), "Checkbox 1 should be selected");
            assertTrue(checkbox2.isSelected(), "Checkbox 2 should be selected");

            // Print final states
            System.out.println("Final State:");
            System.out.println("Checkbox 1 selected: " + checkbox1.isSelected());
            System.out.println("Checkbox 2 selected: " + checkbox2.isSelected());

            System.out.println("driver is "+ driver);
        }


    }

