package Package1;

import Utilities.TestBase;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DownloadTest extends TestBase {
    /*
    Go to https://claruswaysda.github.io/downloadUpload.html
    Click on download
    Verify that 'QAProgram.png' file is downloaded
    */

    @Test
    void downloadTest() throws InterruptedException, IOException {
//        Go to https://claruswaysda.github.io/downloadUpload.html
        driver.get("https://claruswaysda.github.io/downloadUpload.html");

//        Click on download
        Files.deleteIfExists(Path.of(System.getProperty("user.home") + "/Downloads/QAProgram.png"));
        driver.findElement(By.linkText("Download")).click();

//        Verify that 'QAProgram.png' file is downloaded
        Thread.sleep(1000);
        assert Files.exists(Path.of(System.getProperty("user.home") + "/Downloads/QAProgram.png"));
    }}
