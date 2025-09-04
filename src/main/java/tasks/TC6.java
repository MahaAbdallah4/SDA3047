package tasks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC6 {

    public static void main(String[] args) {


        WebDriver driver = new ChromeDriver();

        // Go to the Amazon URL
        driver.get("https://www.amazon.com/");


        String pageSource = driver.getPageSource();

        // Verify that the source code contains "Performance Metrics" or "Gateway"
        if (pageSource.contains("Performance Metrics") || pageSource.contains("Gateway")) {
            System.out.println("The source code contains 'Performance Metrics' or 'Gateway'.");
        } else {
            System.out.println("The source code does not contain 'Performance Metrics' or 'Gateway'.");
        }

        // Close the driver
        driver.quit(); }}
