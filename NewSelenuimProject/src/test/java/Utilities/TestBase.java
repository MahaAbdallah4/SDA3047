package Utilities;

import org.apache.commons.io.FileUtils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

/*
TestBase Class:
We create this class to avoid repeating the same setup and teardown code
in every test class. It uses Java’s OOP (Object-Oriented Programming) concept
of inheritance.

Key points:

Reusability:
Any class that extends TestBase automatically gets access to the driver,
setup(), and teardown() methods.
Child classes don’t need to write these methods again.

Access Modifier:
TestBase is usually placed in a separate package.
To allow child classes to use the driver, it must be declared
as public or protected.
We choose "protected" since only child classes need it, not external classes.

Abstract Class:
We don’t want anyone to create objects of TestBase directly.
To prevent this, we declare TestBase as abstract.
Abstract classes can’t be instantiated; they can only be inherited.

Usage:
We will extend TestBase in our test classes.
The driver variable and common methods are inherited,
which keeps our code shorter, cleaner, and easier to maintain.
*/
    public abstract class TestBase {
    protected WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterEach
    void tearDown() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }

    public void takeFullPageScreenshot() {
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
        String now = new SimpleDateFormat("yyyyMMddhhmmssSSSSS").format(new Date());
        try {
            FileUtils.copyFile(sourceFile, new File(System.getProperty("user.dir") + "\\test_outputs\\screenshots\\pages_screenshot" + now + ".png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void takeElementsScreenshot(WebElement element) {
        File screenshot = element.getScreenshotAs(OutputType.FILE);
        String now = new SimpleDateFormat("yyyyMMddhhmmssSSSSS").format(new Date());
        try {
            FileUtils.copyFile(screenshot, new File(System.getProperty("user.dir") + "\\test_outputs\\screenshots\\elements_screenshot" + now + ".png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}


