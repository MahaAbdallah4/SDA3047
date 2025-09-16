package Tasks;

import Utilities.TestBase;
import com.github.javafaker.Team;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class UserRegistrationScreenshotsTest  extends TestBase {

    @Test
    void userRegistrationAndScreenshots() throws InterruptedException {

        driver.get("https://claruswaysda.github.io/homepage.html");

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String ssn = "557757";

        String firstName = "Maha";
        String lastName = "Abdallah";
        String address = "123 Selenium Street";
        String phone = "5551234567";
        String username = "user" + timestamp;
        String email = "user" + timestamp + "@mail.com";
        String password = "Password123!";

        // 1️ Open registration form
        driver.findElement(By.xpath("//div[@id='menu']/a[1]")).click();

        // 2️ Fill registration form
        WebElement ssnField = driver.findElement(By.id("ssn"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].value='123-45-6789';", ssnField);
        driver.findElement(By.id("first-name")).sendKeys(firstName);
        driver.findElement(By.id("last-name")).sendKeys(lastName);
        driver.findElement(By.id("address")).sendKeys(address);
        driver.findElement(By.id("phone")).sendKeys(phone);
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("confirm-password")).sendKeys(password);

        // 3️ Click Register button
        WebElement registerBtn = driver.findElement(By.xpath("//button[text()='Register']"));
        registerBtn.click();

        Thread.sleep(1000); //


        driver.navigate().back();

        // 4️  Open login form
        driver.findElement(By.xpath("//div[@id='menu']/a[2]")).click();

        // 5 Fill login form
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        WebElement loginBtn = driver.findElement(By.xpath("//button[text()='Login']"));
        loginBtn.click();
        Thread.sleep(2000); // wait for login and confetti animation

        // 6️ Take full page screenshot of homepage after login
        takeFullPageScreenshot();

        // 7️ Take screenshot of 'Celebrate Login' button
        WebElement celebrateBtn = driver.findElement(By.id("clickMeButton"));
        takeElementsScreenshot(celebrateBtn);

        // 8   Capture screenshot of confetti animation/effect
        takeFullPageScreenshot();
    }
}
