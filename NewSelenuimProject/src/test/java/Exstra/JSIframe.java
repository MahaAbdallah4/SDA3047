package Exstra;

import Utilities.TestBase;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JSIframe extends TestBase {
    /*
        Go to https://claruswaysda.github.io/iframe.html
        Type your name in input
        Click on 'Bold' button
        Assert the alert message
    */

    @Test
    void iFrameTest(){
//        Go to https://claruswaysda.github.io/iframe.html
      driver.get("https://claruswaysda.github.io/iframe.html");
//        Type your name in input
        //driver.switchTo().frame("mce_0_ifr");
        driver.switchTo().frame(driver.findElement(By.id("mce_0_ifr")));

        driver.findElement(By.xpath("//input[@placeholder='Type here...']")).sendKeys("hello");


//        Click on 'Bold' button
driver.switchTo().parentFrame();
driver.findElement(By.xpath("//button[.='Bold']")).click();


//        Assert the alert message
String alertMessage = driver.switchTo().alert().getText();
driver.switchTo().alert().accept();
assertEquals("Bold button clicked",alertMessage);


}}
