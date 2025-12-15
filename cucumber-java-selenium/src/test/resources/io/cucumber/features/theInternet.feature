Feature: The Internet
  This feature covers (some) Example pages on 'the-internet.herokuapp.com'

  @TEST_TI_0001
  Scenario: Homepage has a list of links to Expected examples
    Given the page under test is 'https://the-internet.herokuapp.com'
    When the list of pages links is shown
    Then all the expected links are visible

  @TEST_TI_0002
  Scenario: Basic Auth allows validated access
    Given the page under test is 'https://the-internet.herokuapp.com'
    When the Basic Auth example is opened
    And valid credentials are supplied
    Then Congratulations should be displayed

  @TEST_TI_0003
  Scenario: Sortable Data Tables - Example 1 displays the expected 4 results
    Given the user is on the data table page
    When the user verifies the data in the table
      | Last Name | First Name | Email             | Due   | Web Site             | Action          |
      | Smith     | John       | jsmith@gmail.com | $50.00 | http://www.jsmith.com| edit delete     |
      | Bach      | Frank      | fbach@yahoo.com  | $51.00 | http://www.frank.com| edit delete     |
      | Doe       | Jason      | jdoe@hotmail.com | $100.00| http://www.jdoe.com | edit delete     |
      | Conway    | Tim        | tconway@earthlink.net | $50.00 | http://www.timconway.com | edit delete |
    Then the table data should match the expected data