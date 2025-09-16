package Package1;

import Utilities.TestBase;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.nio.file.Path;

public class C40FileUpload02 extends TestBase {
/*
    Go to URL: https://testpages.eviltester.com/styled/basic-html-form-test.html
    Find the path of the file that you want to upload.
    Click on Upload button.
    Verify the upload message.
*/

    @Test
    public void uploadTest() {

        driver.get("https://testpages.eviltester.com/styled/basic-html-form-test.html");

        Path filePath = Path.of(System.getProperty("user.home"), "Downloads", "snapshot.png");
        String filePAth = filePath.toString();


        WebElement fileInput = driver.findElement(By.xpath("(//td)[4]"));
       fileInput.click();




    }

}
