package stepdefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;

public class ArithmeticClass {


    int num1, num2, result;
    String errorMessage = "";

    @Given("the calculator is open")
    public void the_calculator_is_open() {
        System.out.println("Calculator is ready for use.");
    }

    @When("the user adds {int} and {int}")
    public void the_user_adds_and(Integer a, Integer b) {
        num1 = a;
        num2 = b;
        result = num1 + num2;
        System.out.println("Performing addition: " + num1 + " + " + num2 + " = " + result);
    }

    @Then("the result should be {int}")
    public void the_result_should_be(Integer expected) {
        Assert.assertEquals("Result does not match!", (int) expected, result);
        System.out.println("Verified result: " + result);
    }

    @And("the operation should be successful")
    public void the_operation_should_be_successful() {
        System.out.println("Operation completed successfully.");
    }

    @When("the user subtracts {int} from {int}")
    public void the_user_subtracts_from(Integer a, Integer b) {
        num1 = b;
        num2 = a;
        result = num1 - num2;
        System.out.println("Performing subtraction: " + num1 + " - " + num2 + " = " + result);
    }

    @But("the calculator should not display an error")
    public void the_calculator_should_not_display_an_error() {
        Assert.assertTrue("Unexpected error message: " + errorMessage, errorMessage.isEmpty());
        System.out.println("No error message displayed.");
    }

    @When("the user divides {int} by {int}")
    public void the_user_divides_by(Integer a, Integer b) {
        num1 = a;
        num2 = b;
        try {
            result = num1 / num2;
            errorMessage = "";
            System.out.println("Division result: " + result);
        } catch (ArithmeticException e) {
            errorMessage = "Cannot divide by zero";
            System.out.println(errorMessage);
        }
    }

    @Then("an error message should be displayed")
    public void an_error_message_should_be_displayed() {
        Assert.assertFalse("Expected an error message!", errorMessage.isEmpty());
        System.out.println("Error verified: " + errorMessage);
    }

    @And("the result should not be shown")
    public void the_result_should_not_be_shown() {
        Assert.assertFalse("Error expected but result was shown", errorMessage.isEmpty());
        System.out.println("Result is not displayed due to error.");
    }
}

