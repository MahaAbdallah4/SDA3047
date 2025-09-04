package tasks2;



import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TC4 {

        private static WebDriver driver;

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
        public void testMultipleNavigationAndVerification() {
            // Navigate to Google
            driver.get("https://www.google.com/");
            assertEquals("Google", driver.getTitle(), "Title should be 'Google'.");

            // Navigate to YouTube
            driver.get("https://www.youtube.com/");
            assertEquals("YouTube", driver.getTitle(), "Title should be 'YouTube'.");

            // Navigate to LinkedIn
            driver.get("https://www.linkedin.com/");
            assertEquals("LinkedIn", driver.getTitle(), "Title should be 'LinkedIn'.");
        }

        @Test
        public void testBackAndForwardNavigation() {
            // Navigate to Google
            driver.get("https://www.google.com/");
            // Navigate to YouTube
            driver.get("https://www.youtube.com/");
            // Navigate to LinkedIn
            driver.get("https://www.linkedin.com/");

            // Navigate back twice
            driver.navigate().back();
            driver.navigate().back();
            assertEquals("Google", driver.getCurrentUrl(), "URL should be of Google.");

            // Navigate forward twice
            driver.navigate().forward();
            driver.navigate().forward();
            assertEquals("https://www.linkedin.com/", driver.getCurrentUrl(), "URL should be of LinkedIn.");
        }

        @AfterAll
        public static void tearDown() {
            // Close the browser
            if (driver != null) {
                driver.quit();
            }
        }}
