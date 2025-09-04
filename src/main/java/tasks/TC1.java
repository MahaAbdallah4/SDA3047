package tasks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC1
{
    public static void main (String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        // Navigate to URL: https://clarusway.com/
        driver.navigate().to("https://clarusway.com/");
        Thread.sleep(3000);

        //Navigate to URL: http://amazon.com/
        driver.navigate().to("http://amazon.com/");
        Thread.sleep(3000);


        //Come back to the Clarusway using the back command.
        driver.navigate().back();
        Thread.sleep(3000);

        //Again go back to the amazon website using forward command
        driver.navigate().forward();
        Thread.sleep(3000);

        //Refresh the Browser using refresh command.
        driver.navigate().refresh();
        Thread.sleep(3000);
        //Close the Browser.
        driver.quit();




    }




}
