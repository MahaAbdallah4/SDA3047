

@smoke
Feature: Arithmetic Operations
  As a user
  I want to perform basic arithmetic operations
  So that I can  verify simple mathematical calculations

  @positive
  Scenario: Addition of two positive numbers
    Given the calculator is open
    When the user adds 5 and 7
    Then the result should be 12
    And the operation should be successful

  @negative
  Scenario: Subtraction resulting in a negative number
    Given the calculator is open
    When the user subtracts 10 from 4
    Then the result should be -6
    But the calculator should not display an error

  @negative
  Scenario: Division by zero (error case)
    Given the calculator is open
    When the user divides 9 by 0
    Then an error message should be displayed
    And the result should not be shown