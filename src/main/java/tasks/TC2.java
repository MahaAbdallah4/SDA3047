package tasks;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC2 {

    public static void main (String[] args) throws InterruptedException {
    //Task2:

        WebDriver driver = new ChromeDriver();
    //•Open URL: https://www.google.com/
        driver.get("https://www.google.com/");
    //•Maximize the window.
        driver.manage().window().maximize();

        //•Print the position and size of the page.
        Dimension size = driver.manage().window().getSize();
        Point position = driver.manage().window().getPosition();
        System.out.println("Maximized Position: " + position);
        System.out.println("Maximized Size: " + size);

        //•Minimize the page.
        driver.manage().window().minimize();
    //•Wait 5 seconds in the icon state and maximize the page.
        Thread.sleep(5000);
    //•Print the position and dimensions of the page in maximized state.
        driver.manage().window().maximize();
        size = driver.manage().window().getSize();
        position = driver.manage().window().getPosition();
        System.out.println("Maximized Position after re-maximize: " + position);
        System.out.println("Maximized Size after re-maximize: " + size);
    //•Make the page fullscreen.
        driver.manage().window().fullscreen();
    //•Close the Browser.
        driver.quit();

    }}
