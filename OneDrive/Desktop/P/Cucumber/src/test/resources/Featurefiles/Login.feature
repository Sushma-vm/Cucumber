Feature: As an admin user, I should be able to login


  Background: User should be able to login with valid credentials
    Given User is able to access the application
    When User enters "admin@email.com" in the email field
    When User enters "admin@123" in password field
    And User clicks on login button
    Then User should be able to access dashboard


  @Smoke
  Scenario Outline: User lands on practise page
    When User clicks on menu and "<option>" option
    Then Practise page is displayed

    Examples:
      | option    |
      | Practise  |


  @Smoke
  Scenario Outline: Search Courses
    When user clicks on manage courses
    And searches for "<course>"
    Then course name is validated with "<course>"
    Examples:
    | course |
    |  Selenium |
    |  Playwright |
    | For |
