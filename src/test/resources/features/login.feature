@socialhike @login
Feature: SocialHike user login

  As a Social Hike user
  I want to sign in with my account
  So that I can reach my home dashboard

  @smoke
  Scenario: Successful login with valid credentials
    Given the user is on the Social Hike login screen
    When the user signs in with email "tester03@yopmail.com" and password "Tester@123"
    Then the user should land on the home screen

  @regression
  Scenario Outline: Login with invalid credentials is rejected
    Given the user is on the Social Hike login screen
    When the user signs in with email "<email>" and password "<password>"
    Then the user should stay on the login screen

    Examples:
      | email                | password    |
      | wrong@yopmail.com    | WrongPass1  |
      | tester03@yopmail.com | BadPass999  |
