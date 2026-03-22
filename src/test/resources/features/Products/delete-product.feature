Feature: Delete a product

  Scenario: Delete a specific product by ID
    * def productId = 1

    Given url baseUrl
    And path "/products/" + productId
    When method delete
    Then status 200

