package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.Driver;

import java.time.Duration;

public class ParameterizationSteps {



    WebDriver driver = Driver.getDriver();

    @Given("the user navigates to the login page")
    public void the_user_navigates_to_the_login_page() {
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }

    @When("the user logs in with username {string} and password {string}")
    public void the_user_logs_in_with_username_and_password(String username, String password) {
        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys(username);

        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(password);

        driver.findElement(By.id("submit")).click();
    }

    @Then("the user should see {string}")
    public void the_user_should_see(String expectedMessage) {
        String actualMessage = driver.findElement(By.cssSelector(".alert")).getText();
        Assert.assertTrue(actualMessage.contains(expectedMessage));
    }
}

    // For failed login, there's an error div
//            if (expectedMessage.contains("Password is required")) {
//                actualMessage = driver.findElement(By.id("error")).getText();
//            } else {
//                // For successful login, we check the header
//                actualMessage = driver.findElement(By.tagName("h1")).getText();
//            }
//
//            System.out.println("Expected: " + expectedMessage + " | Actual: " + actualMessage);
//            Assert.assertTrue(actualMessage.contains(expectedMessage));
//        }
//    }


