package Tasks;

import Utilities.TestBase;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DrawTriangleTest extends TestBase {


    String URL = "https://claruswaysda.github.io/Draw.html";


    @Test
    void drawTriangleAndReset() {
        driver.get(URL);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait for canvas to be visible
        WebElement canvas = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("myCanvas"))
        );

        Actions actions = new Actions(driver);

        // Draw a triangle on the canvas
        actions.moveToElement(canvas, 50, 50)   // start point inside canvas
                .clickAndHold()
                .moveByOffset(100, 0)           // line to the right
                .moveByOffset(-50, 100)         // diagonal down-left
                .moveByOffset(-50, -100)        // back up to start
                .release()
                .perform();

        System.out.println("Triangle drawn!");

        // Locate Reset button by visible text
        WebElement resetBtn = driver.findElement(By.xpath("//button[text()='Reset']"));
        resetBtn.click();

        // Assert reset button is still displayed
        assertTrue(resetBtn.isDisplayed(), "Reset button should still be visible after reset");

        System.out.println("Canvas reset!");
    }
}

