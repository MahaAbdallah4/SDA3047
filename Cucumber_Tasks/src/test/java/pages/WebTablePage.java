package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.Driver;

import java.time.Duration;

public class WebTablePage {

    WebDriver driver;
    WebDriverWait wait;

    public WebTablePage() {
        this.driver = Driver.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Open page
    public WebTablePage openPage() {
        driver.get("https://demoqa.com/webtables"); // replace with actual URL
        return this;
    }

    // Click Add button
    public WebTablePage clickAdd() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("addNewRecordButton"))).click();
        return this;
    }

    // Add record
    public WebTablePage addRecord(String firstName, String lastName, String email, String age, String salary, String department) {
        driver.findElement(By.id("firstName")).sendKeys(firstName);
        driver.findElement(By.id("lastName")).sendKeys(lastName);
        driver.findElement(By.id("userEmail")).sendKeys(email);
        driver.findElement(By.id("age")).sendKeys(age);
        driver.findElement(By.id("salary")).sendKeys(salary);
        driver.findElement(By.id("department")).sendKeys(department);
        driver.findElement(By.id("submit")).click();
        return this;
    }

    // Search record
    public WebTablePage search(String keyword) {
        WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("searchBox")));
        box.clear();
        box.sendKeys(keyword);
        return this;
    }

    // Check if record exists
    public boolean isRecordPresent(String name) {
        return driver.findElements(By.xpath("//div[@class='rt-tr-group']//div[contains(text(),'" + name + "')]")).size() > 0;
    }

    // Delete record
    public WebTablePage deleteRecord(String keyword) {
        WebElement deleteBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[text()='" + keyword + "']/following-sibling::div//span[@title='Delete']")));
        deleteBtn.click();
        return this;
    }

    // Edit record
    public WebTablePage editRecord(String existingName, String firstName, String lastName, String email) {
        WebElement editBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[text()='" + existingName + "']/following-sibling::div//span[@title='Edit']")));
        editBtn.click();
        driver.findElement(By.id("firstName")).clear();
        driver.findElement(By.id("firstName")).sendKeys(firstName);
        driver.findElement(By.id("lastName")).clear();
        driver.findElement(By.id("lastName")).sendKeys(lastName);
        driver.findElement(By.id("userEmail")).clear();
        driver.findElement(By.id("userEmail")).sendKeys(email);
        driver.findElement(By.id("submit")).click();
        return this;
    }
}
