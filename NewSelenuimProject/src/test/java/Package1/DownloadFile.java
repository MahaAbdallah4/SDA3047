package Package1;

import Utilities.TestBase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


public class DownloadFile extends TestBase {
    /*
Go to URL: https://the-internet.herokuapp.com/download
    Download selenium-login_exeption.png
    Verify if the file downloaded successfully.
*/



        @Test
        public void fileDownloadTest() throws InterruptedException, IOException {
            // Go to URL
            driver.get("https://the-internet.herokuapp.com/download");

            // Download selenium-snapshot.png
            driver.findElement(By.linkText("selenium-snapshot.png")).click();

            // Wait for download (better than fixed sleep, but keep it simple here)
            Thread.sleep(5000);

            // Correct way to build file path
            Path path = Path.of(System.getProperty("user.home"), "Downloads", "selenium-snapshot.png");

            System.out.println("Expected path = " + path);

            // Verify the file exists
            Assertions.assertTrue(Files.exists(path), " File not downloaded: " + path);

            System.out.println("File downloaded successfully!");

            // Cleanup after test (optional)
            Files.deleteIfExists(path);


}}