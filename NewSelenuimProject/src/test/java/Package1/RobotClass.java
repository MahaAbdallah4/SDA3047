package Package1;

import org.junit.jupiter.api.Test;

import java.awt.*;
import java.awt.event.KeyEvent;

public class RobotClass {

    public void robotClassKeyboardTest1() throws AWTException, InterruptedException {

        Robot robot= new Robot();
        // This pause is given so that we can click on the script. Robot will write "sout" on the screen
        Thread.sleep(3000);

        robot.keyPress(KeyEvent.VK_S);
        robot.keyRelease(KeyEvent.VK_S);

        robot.keyPress(KeyEvent.VK_0);
        robot.keyRelease(KeyEvent.VK_0);


        robot.keyPress(KeyEvent.VK_T);
        robot.keyRelease(KeyEvent.VK_T);


        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        // Select All

        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_A);
        robot.keyRelease(KeyEvent.VK_A);
        robot.keyRelease(KeyEvent.VK_CONTROL);


        Thread.sleep(3000);
        // robot.keyPress(KeyEvent.VK_CONTROL); // Windows users


        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_C);
        robot.keyRelease(KeyEvent.VK_C);
        robot.keyRelease(KeyEvent.VK_CONTROL);

        // Copy the selected text
        robot.keyPress(KeyEvent.VK_DELETE);
        robot.keyRelease(KeyEvent.VK_DELETE);

        Thread.sleep(1000);

        // Paste the copied text
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);

        Thread.sleep(2000);




    }

    @Test
    public void robotClassKeyboardTest2(){



    }
}

