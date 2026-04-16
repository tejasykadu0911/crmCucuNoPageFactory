Feature: Login feature

  Scenario: Verify home page
    Given Login to home page
    When verify usernamelabel
    And click on contacts
    Then close home application
