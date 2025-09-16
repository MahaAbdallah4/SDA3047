package Package1;

import Utilities.TestBase;
import org.apache.commons.io.FileUtils;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TakeScreenShot extends TestBase {
/*

    Go to Google
    Take full page screenshot
    Take a specific element's screenshot
*/

    @Test
    public void screenShotTest() throws IOException {
 //       Go to Clarusway
        driver.get("https://google.com");

 //       Take full page screenshot
        //FileUtils.copyFile(screenShot,new File("./target/test-output/googleSs.png"));

 //       Take a specific element's screenshot
 }
}
