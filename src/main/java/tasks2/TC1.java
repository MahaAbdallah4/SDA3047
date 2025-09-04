package tasks2;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertEquals;
public class TC1 {
    private WebDriver driver;


    @BeforeEach
    public void setUp() {

        // Initialize the Chrome driver
        driver = new ChromeDriver();
        // Maximize the browser window
        driver.manage().window().maximize();
    }

    @Test
    public void testBrowserHistory() {

        driver.get("https://www.wikipedia.org/");
        assertEquals("Wikipedia", driver.getTitle());

        // Navigate to Google
        driver.get("https://www.google.com/");
        assertEquals("Google", driver.getTitle());

        // Navigate back to Wikipedia
        driver.navigate().back();
        assertEquals("Wikipedia", driver.getTitle());

        // Navigate forward to Google
        driver.navigate().forward();
        assertEquals("Google", driver.getTitle());

        // Navigate back to Wikipedia again
        driver.navigate().back();
        assertEquals("Wikipedia", driver.getTitle());

        // Navigate forward to Google again
        driver.navigate().forward();
        assertEquals("Google", driver.getTitle());
    }

    @Test
    public void testRefresh() {

        driver.get("https://www.google.com/");
        assertEquals("Google", driver.getTitle());

        // Refresh the page
        driver.navigate().refresh();
        // Assert that the title still contains "Google"
        assertEquals("Google", driver.getTitle());
    }

    @AfterEach
    public void tearDown() {
        // Close the browser
        if (driver != null) {
            driver.quit();
        }
    }
}

