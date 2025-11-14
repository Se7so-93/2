Feature: Login

  Background:
    Given user has an account

  @Bonus1,2
  Scenario Outline: user enter username and password
    When user logs in with Username "<User>" and Password "<Pass>"
    Then User shouldn't redirect ot the products page

    Examples:
      | User            | Pass         |
      | Hussein         | 123456       |
      | locked_out_user | secret_sauce |

  @Bonus3
  Scenario Outline: user Checkout with Missing Information
    When user logs in with Username "<User>" and Password "<Pass>"
    Then User should redirect to the products page and choose product
    And checkout with missing data

    Examples:
      | User            | Pass         |
      | standard_user   | secret_sauce |

