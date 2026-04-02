
Feature: DemoQA Home Page Search
  As a user
  I want to open DemoQA website
  And perform a search operation

  Scenario: User searches for selenium on DemoQA
    Given I open the DemoQA website
    When I click on the Join Now button
    And I click on the selenium traning
    And I click on gotoregister
    And I click on the search button
    Then the search results should be displayed
