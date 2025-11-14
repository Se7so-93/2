Feature: Bonus

  Background:
    Given user on login page

  @Bonus1,2
  Scenario Outline: user enter username and password
    When user logs in with invalid Username "<User>" and Password "<Pass>"
    Then User shouldn't redirect ot the products page

    Examples:
      | User            | Pass         |
      | Hussein         | 123456       |
      | locked_out_user | secret_sauce |

  @Bonus3
  Scenario Outline: Leave a checkout field blank and click Continue
    When user logs in with valid Username "<User>" and Password "<Pass>"
    Then User on the product page and add some products
    And user go to checkout page and miss some data
    Examples:
      | User          | Pass         |
      | standard_user | secret_sauce |

  @Bonus4
  Scenario Outline: Remove Item from Cart
    When user logs in with valid username "<User>" and password "<Pass>"
    Then User add product then remove
    And user click on continue
    Examples:
      | User          | Pass         |
      | standard_user | secret_sauce |