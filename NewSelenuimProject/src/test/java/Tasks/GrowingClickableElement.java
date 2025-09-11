package Tasks;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

public class GrowingClickableElement {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = new EdgeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @Test
    public void testGrowingClickable() {
        // Step 1: Go to the URL
        driver.get("https://testpages.herokuapp.com/styled/challenges/growing-clickable.html");

        // Step 2: Click the "Click Me!" button
        WebElement clickMeButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("growbutton")));

        clickMeButton.click();

        // Step 3: Verify "Event Triggered" appears
        WebElement eventTriggeredMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("growbuttonstatus")));
        assertTrue(eventTriggeredMessage.isDisplayed());
    }

    @AfterEach
    void tearDown() throws InterruptedException {

        Thread.sleep(3000);
        driver.quit();
    }}






