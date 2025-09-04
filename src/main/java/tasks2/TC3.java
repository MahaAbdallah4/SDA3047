package tasks2;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TC3 {




        private WebDriver driver;

        @BeforeEach
        public void setUp() {
            // Set the path for the ChromeDriver
            System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
            // Initialize the Chrome driver
            driver = new ChromeDriver();
        }

        @Test
        public void testBrowserSize() {
            // Navigate to BBC website
            driver.get("https://www.bbc.com/");

            // Set browser size to 800x600
            driver.manage().window().setSize(new Dimension(800, 600));

            // Assert the window size
            Dimension size = driver.manage().window().getSize();
            assertEquals(800, size.getWidth(), "Width should be 800 pixels.");
            assertEquals(600, size.getHeight(), "Height should be 600 pixels.");
        }

        @Test
        public void testBrowserPosition() {
            // Navigate to BBC website
            driver.get("https://www.bbc.com/");

            // Move the window to position (100, 100)
            driver.manage().window().setPosition(new Point(100, 100));

            // Assert the window position
            Point position = driver.manage().window().getPosition();
            assertEquals(100, position.getX(), "X position should be 100 pixels.");
            assertEquals(100, position.getY(), "Y position should be 100 pixels.");
        }

        @AfterEach
        public void tearDown() {
            // Close the browser
            if (driver != null) {
                driver.quit();
            }
        }
}

