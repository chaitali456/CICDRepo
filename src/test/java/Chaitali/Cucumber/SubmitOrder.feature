Feature: Purchase the order from Ecommerce website

  Background: User landed on Login page

    Scenario Outline: Postive test of submitting the order
      Given Logged in with <UserName> and <Password>
      When I add <PodName> to cart
      And Checkout <ProdName> and submit the order
      Then "Thankyou for the order." message is displayed on Confirmaton page

      Examples:
        | UserName         | Password     |ProdName           |
        |   Jiya@gmail.com | 12345678     |   ADIDAS ORIGINAL |