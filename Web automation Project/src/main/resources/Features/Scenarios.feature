Feature: Scenario

  Background:
    Given user open login page

  @step1
  Scenario Outline: user login with his account
    When user logs in with Uname "<User>" and Pword "<Pass>"
    Then User redirect to the products page and add it's first product
    And User add it's second product
    And User proceed to checkout
    And user logout successfully after purchasing

    Examples:
      | User          | Pass         |
      | standard_user | secret_sauce |

