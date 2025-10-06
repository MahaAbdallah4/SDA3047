@Parameterization
Feature: Parameterization Practice

  Background:
    Given the user navigates to the login page

  @smoke @login
  Scenario: Login with admin
    When the user logs in with username "admin" and password "admin123"
    Then the user should see "Welcome Administrator"

  @smoke @login
  Scenario: Login with user
    When the user logs in with username "user" and password "user456"
    Then the user should see "Welcome User"

  @smoke @login
  Scenario: Login with guest
    When the user logs in with username "guest" and password ""
    Then the user should see "Password is required"

  @login
  Scenario: Login with teacher
    When the user logs in with username "teacher" and password "teacher123"
    Then the user should see "Welcome Teacher"

  @login
  Scenario: Login with student
    When the user logs in with username "student" and password "student123"
    Then the user should see "Welcome Student"