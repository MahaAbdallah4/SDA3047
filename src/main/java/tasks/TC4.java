package tasks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TC4 {
    public static void main(String[] args) {




        WebDriver driver = new FirefoxDriver();

        // Go to YouTube
        driver.get("https://www.youtube.com/");

        // Verify the page title contains the word "video"
        String title = driver.getTitle();
        if (title.toLowerCase().contains("video")) {
            System.out.println("The page title contains the word 'video': " + title);
        } else {
            System.out.println("The page title does not contain the word 'video': " + title);
        }

        // Close the driver
        driver.quit();
    }
}




