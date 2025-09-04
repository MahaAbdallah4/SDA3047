package tasks2;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC2 {


        private WebDriver driver;

        @BeforeEach
        public void setUp() {
            // Set the path for the ChromeDriver
            System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
            // Initialize the Chrome driver
            driver = new ChromeDriver();
            // Maximize the browser window
            driver.manage().window().maximize();
        }


        @Test
        public void testSeleniumPageSource() {
            // Navigate to Selenium website
            driver.get("https://www.selenium.dev/");
            // Verify that the page source contains the word "WebDriver"
            String pageSource = driver.getPageSource();
            assertTrue(pageSource.contains("WebDriver"), "Page source does not contain 'WebDriver'.");
        }

        @Test
        public void testPythonPageSource() {
            // Navigate to Python website
            driver.get("https://www.python.org/");
            // Verify that the page source contains the word "Python"
            String pageSource = driver.getPageSource();
            assertTrue(pageSource.contains("Python"), "Page source does not contain 'Python'.");
        }

        @AfterEach
        public void tearDown() {
            // Close the browser
            if (driver != null) {
                driver.quit();
            }
        }
    }

