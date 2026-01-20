Feature: User Profile Management
  As a logged in user
  I want to manage my profile
  So that I can keep my information up to date

  Scenario: Update profile information
    Given I am logged in
    And I am on the profile page
    When I update my name to "John Doe"
    And I update my email to "john@example.com"
    And I click save
    Then I should see a success message
    And my profile should be updated
