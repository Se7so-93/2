Feature: Login

  Background:
    Given user has an account

  @valid-login @1 @regression
    Scenario Outline: user enter vaild data
    When user logs in with Username "<username>" and Password "<password>"
    Then User should redirect ot the products page

    Examples:
   | username | password |
    | standard_user | secret_sauce     |



  @invalid-login @2
  Scenario Outline: user enter invaild data
    When user logs in with Username "<username>" and Password "<password>"
    Then User should see an error message "<Errormessage>"

    Examples:
      | username | password | Errormessage|
      |               |                     | Epic sadface: Username is required |
      | standard_user |                     |Epic sadface: Password is required |
      |               |    secret_sauce     |   Epic sadface: Username is required   |
      | standard_user |    secret_sau       | Epic sadface: Username and password do not match any user in this service |
     | locked_out_user  | 123456   | Epic sadface: Username and password do not match any user in this service      |


  @Cart @regression
  Scenario:
      Given user has an account
      When user logs in with Username "standard_user" and Password "secret_sauce"
      Then User should redirect ot the products page
      And user add products to cart
      And user go to cart bage
