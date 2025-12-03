Feature: Login to Application Feature

  Scenario:S1-Login to App using valid credential
    Given user is on login page
    When user enter  valid user name
    And user enter  valid password
    And user click on login button
    Then home should be visible

Scenario: S2- Login to App using invalid credential
  Given user is on login page
  When  user enter  invalid user name
  And user enter  invalid password
  And user click on login button
  Then home should not be visible