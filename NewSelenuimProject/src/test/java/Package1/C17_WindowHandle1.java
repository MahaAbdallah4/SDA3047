package Package1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class C17_WindowHandle1 {
  WebDriver driver;
   /*
    Open empty window
    Go to https://www.google.com/ in the open tab
    Create new tab
    Go to https://www.linkedin.com/ in the open tab
    Create new window
    Go to https://clarusway.com/ in the window that opens
*/

    @Test
    void name(){

    //Open empty window
        driver.get("about:blank");
        String firstWindowHandle = driver.getWindowHandle();
        System.out.println("firstWindowHandle= "+ firstWindowHandle);


        driver.switchTo().newWindow(WindowType.TAB);
        String secendWindowHandle = driver.getWindowHandle();


    // Go to https://www.google.com/ in the open tab



        driver.get("https://www.google.com/");
   // Create new tab
        driver.switchTo().newWindow(WindowType.TAB);
        String thirdWindowHandle = driver.getWindowHandle();


        // Go to https://www.linkedin.com/ in the open tab

        driver.get("https://www.linkedin.com/");

    //Create new window
        driver.switchTo().newWindow(WindowType.WINDOW);
        String forthWindowHandle = driver.getWindowHandle();


        //Go to https://clarusway.com/ in the window that opens

   driver.get("https://clarusway.com/");


    }
    @BeforeEach
    void setUp() {
        driver= new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
}}
