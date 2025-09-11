package Package1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class C10Dropdown {

    WebDriver driver;
    String url = "https://the-internet.herokuapp.com/dropdown";


    @Test
    void oldDropDownMenuTest() {
        By dropdown = By.id("dropdown");
      //Go to URL: https://the-internet.herokuapp.com/dropdown
        driver.get(url);
//Create method selectByIndexTest and Select Option 1 using index .
        WebElement dropdownElement = driver.findElement(dropdown);
        selectByIndex(1,dropdownElement);

//Create method selectByValueTest Select Option 2 by value.
        String value = "2";
        selectByValue( value,dropdownElement);
//Create method selectByVisibleTextTest Select Option 1 value by visible text.
//Create method printAllTest Print all dropdown value.
        printAllTest(dropdownElement);
//Verify the dropdown has Option 2 text.
        Select select = new Select(dropdownElement);
        List<WebElement> options = select.getOptions();
        boolean hasOption2 = false;

        for (WebElement option:options){
            if (option.getText().equals("Option 2")){
                hasOption2 =true;
            }
        }
        Assertions.assertTrue(hasOption2);
//Create method printFirstSelectedOptionTest Print first selected option.
//Find the size of the dropdown, Print "Expected Is Not Equal Actual" if there are not 3 elements in the dropdown.
//Assertions.assertEquals(2,options.size(),"Expected Is Not Equal Actual");

        System.out.println(options.getFirst().isEnabled());
        options.get(1).click();
        System.out.println(options.get(1).isSelected());
        System.out.println(options.get(1).isEnabled());
    }

    private void printAllTest(WebElement dropdown) {
        Select select = new Select(dropdown);
        select.getOptions().forEach(t-> System.out.println(t.getText()));
    }

    private void selectByValue(String value, WebElement dropdown) {
        Select select = new Select(dropdown);
        select.selectByValue(value);

    }

    private void selectByIndex(int i,WebElement dropdown) {
        Select select = new Select(dropdown);
        select.selectByIndex(i);
    }


    @BeforeEach
    void setUp() {
        driver= new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}


