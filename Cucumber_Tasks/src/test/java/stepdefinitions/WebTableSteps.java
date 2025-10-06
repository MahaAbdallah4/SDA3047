package stepdefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.WebTablePage;

public class WebTableSteps {
    WebTablePage webTable = new WebTablePage();

    @Given("the user opens the web table page")
    public void the_user_opens_the_web_table_page() {
        webTable.openPage();
    }

    @When("the user adds a new record with first name {string}, last name {string}, email {string}, age {string}, salary {string}, department {string}")
    public void the_user_adds_a_new_record(String firstName, String lastName, String email, String age, String salary, String department) {
        webTable.clickAdd()
                .addRecord(firstName, lastName, email, age, salary, department);
    }

    @Then("the user should see {string} appear in the table")
    public void the_user_should_see_appear_in_the_table(String name) {
        Assert.assertTrue("Record not found: " + name, webTable.isRecordPresent(name));
    }

    @When("the user searches for {string}")
    public void the_user_searches_for(String keyword) {
        webTable.search(keyword);
    }

    @Then("the user should see {string} in the table")
    public void the_user_should_see_in_the_table(String name) {
        Assert.assertTrue("Record not found: " + name, webTable.isRecordPresent(name));
    }

    @When("the user deletes the record with the keyword {string}")
    public void the_user_deletes_the_record_with_the_keyword(String keyword) {
        webTable.deleteRecord(keyword);
    }

    @Then("the user should no longer see {string} in the table")
    public void the_user_should_no_longer_see_in_the_table(String keyword) {
        Assert.assertFalse("Record still exists: " + keyword, webTable.isRecordPresent(keyword));
    }

    @When("the user edits the record {string} to change first name to {string}, last name to {string}, and email to {string}")
    public void the_user_edits_the_record(String existingName, String firstName, String lastName, String email) {
        webTable.editRecord(existingName, firstName, lastName, email);
    }
}