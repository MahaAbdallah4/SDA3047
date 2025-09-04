package tasks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC5 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        String expectedUrl = "https://www.facebook.com/";
        driver.get(expectedUrl);

        // Verify expected equals actual URL
        String actualUrl = driver.getCurrentUrl();
        if (actualUrl.equals(expectedUrl)) {
            System.out.println("Expected URL matches actual URL: " + actualUrl);
        } else {
            System.out.println("Expected URL does not match actual URL. Actual: " + actualUrl);
        }

        // Verify expected contains the word "Facebook"
        if (actualUrl.contains("facebook")) {
            System.out.println("The URL contains the word 'Facebook'.");
        } else {
            System.out.println("The URL does not contain the word 'Facebook'.");
        }

        // Close the driver
        driver.quit();
    }
}

