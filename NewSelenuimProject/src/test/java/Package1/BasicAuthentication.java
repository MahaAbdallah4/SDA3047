package Package1;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;

public class BasicAuthentication {
    //Go to URL: https://the-internet.herokuapp.com/basic_auth
    //Username: admin
    //Password: admin

    //Syntax:  driver.get("https://USERNAME:PASSWORD@URL");

    //Authenticate using the above method and test data.
    //https://admin:admin@the-internet.herokuapp.com/basic_auth
    //Verify the congratulations message.


    @Test
    void AuthenticaionTest() throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/basic_auth");
        Thread.sleep(3000);
        Assertions.assertTrue(driver.findElement(By.xpath("//h3[.='Basic Auth']")).isDisplayed());
        driver.quit();




    }
}
