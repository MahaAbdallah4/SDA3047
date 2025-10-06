
@management
Feature: Manage Users in the Web Table

  Background:
    Given the user opens the web table page

  @smoke @create
  Scenario: Adding a new user
    When the user adds a new record with first name "John", last name "Doe", email "john@example.com", age "30", salary "5000", department "IT"
    Then the user should see "John" appear in the table

  @smoke @search
  Scenario: Searching for a user
    When the user searches for "John"
    Then the user should see "John" in the table

  @smoke @delete
  Scenario: Deleting a user
    When the user deletes the record with the keyword "John"
    Then the user should no longer see "John" in the table

  @update
  Scenario: Editing a user
    When the user edits the record "John" to change first name to "Johnny", last name to "Doe", and email to "johnny@example.com"
    Then the user should see "Johnny" in the table
