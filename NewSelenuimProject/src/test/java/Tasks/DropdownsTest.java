package Tasks;

import Utilities.TestBase;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DropdownsTest extends TestBase {

    String URL = "https://claruswaysda.github.io/Dropdowns.html";

    @Test
    void handleDifferentDropdowns() {
        driver.get(URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. Traditional Dropdown -> select 'Ford'
        WebElement traditionalDropdown = driver.findElement(By.id("carSelect"));
        Select select1 = new Select(traditionalDropdown);
        select1.selectByVisibleText("Ford");
        assertTrue(select1.getFirstSelectedOption().getText().equals("Ford"),
                "Ford should be selected in Traditional Dropdown");

        // 2. Multi-Select Dropdown -> select 'Mercedes'
        WebElement multiDropdown = driver.findElement(By.id("multiCarSelect"));
        Select select2 = new Select(multiDropdown);
        select2.selectByVisibleText("Mercedes");
        assertTrue(select2.getAllSelectedOptions().stream()
                        .anyMatch(option -> option.getText().equals("Mercedes")),
                "Mercedes should be selected in Multi-Select Dropdown");

        // 3. Custom Dropdown (Bootstrap-like) -> select 'BMW'
        WebElement customDropdown = driver.findElement(By.id("customDropdown"));
        customDropdown.click();

        // Wait for list to appear and select BMW
        WebElement bmwOption = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='customList']//div[text()='BMW']"))
        );
        bmwOption.click();

        //  Wait until the button text updates to "BMW"
        wait.until(ExpectedConditions.textToBePresentInElement(customDropdown, "BMW"));
        assertTrue(customDropdown.getText().contains("BMW"),
                "BMW should be selected in Custom Dropdown");

        // 4. Static Auto-Suggest Dropdown -> select 'Tesla Model 3'
        WebElement staticAuto = driver.findElement(By.id("staticInput"));
        staticAuto.sendKeys("Tesla");
        // Wait for suggestion list to appear
        WebElement teslaModel3 = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='staticSuggestions']//div[text()='Tesla Model 3']"))
        );
        teslaModel3.click();

        assertTrue(staticAuto.getAttribute("value").equals("Tesla Model 3"),
                "Tesla Model 3 should be entered in Static Auto-Suggest Dropdown");
        // 5. Dynamic Auto-Suggest Dropdown -> select 'Toyota'
        WebElement dynamicAuto = driver.findElement(By.id("dynamicInput"));
        dynamicAuto.sendKeys("To");

        // Wait for "Toyota" option to appear
        WebElement toyotaOption = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='dynamicSuggestions']//div[text()='Toyota']"))
        );
        toyotaOption.click();

        // Verify selection
        wait.until(ExpectedConditions.attributeToBe(dynamicAuto, "value", "Toyota"));
        assertTrue(dynamicAuto.getAttribute("value").equals("Toyota"),
                "Toyota should be selected in Dynamic Auto-Suggest Dropdown");
        System.out.println("All dropdown selections completed successfully!");
    }
}



