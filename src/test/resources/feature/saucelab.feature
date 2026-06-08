Feature: SauceDemo end-to-end flows

Scenario Outline: Login with different credentials
  Given user is on login page
  When user logs in with username "<username>" and password "<password>"
  Then login result should be "<result>"

Examples:
  | username        | password     | result       |
  | standard_user   | secret_sauce | success      |
  | locked_out_user | secret_sauce | error_locked |
  | invalid_user    | wrong_pass   | error        |

Scenario Outline: Add product to cart
  Given user is logged in and on inventory page
  When user adds "<product>" to cart
  Then "<product>" should be present in cart

Examples:
  | product                 |
  | Sauce Labs Backpack     |
  | Sauce Labs Bike Light   |
  | Sauce Labs Bolt T-Shirt |

Scenario: Logout from inventory
  Given user is logged in and on inventory page
  When user logs out
  Then user should return to login page

Scenario Outline: Checkout with different user information
  Given user is on checkout information page
  When user enters first name "<firstName>" last name "<lastName>" and zip "<zip>"
  Then checkout overview page should be displayed

Examples:
  | firstName | lastName | zip   |
  | John      | Doe      | 12345 |
  | Jane      | Smith    | 54321 |
  | Bob       | Johnson  | 99999 |