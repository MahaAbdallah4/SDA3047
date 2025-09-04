package tasks;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC3 {
    public static void main(String[] args) throws InterruptedException {

        // Create a new instance of the Chrome driver
        WebDriver driver = new ChromeDriver();

        // Open Amazon URL
        driver.get("https://www.amazon.com/");

        // Get and print the initial position and size of the page
        Dimension initialSize = driver.manage().window().getSize();
        Point initialPosition = driver.manage().window().getPosition();
        System.out.println("Initial Position: " + initialPosition);
        System.out.println("Initial Size: " + initialSize);

        // Adjust the position and size of the page
        driver.manage().window().setPosition(new Point(100, 100)); // Set desired position
        driver.manage().window().setSize(new Dimension(800, 600)); // Set desired size

        // Wait for a moment to allow the changes to take effect
        Thread.sleep(2000);

        // Get and print the new position and size of the page
        Dimension newSize = driver.manage().window().getSize();
        Point newPosition = driver.manage().window().getPosition();
        System.out.println("New Position: " + newPosition);
        System.out.println("New Size: " + newSize);

        // Verify the changes
        if (newPosition.equals(new Point(100, 100)) && newSize.equals(new Dimension(800, 600))) {
            System.out.println("Position and size adjusted successfully.");
        } else {
            System.out.println("Adjustment failed.");
        }

        // Close the browser
        driver.quit();

    }


}
