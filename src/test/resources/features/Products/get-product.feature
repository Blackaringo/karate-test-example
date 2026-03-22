Feature: Get A Single Product

  Scenario: Retrieve details of a specific product by ID
    * def ProductResponseMapper = Java.type("response.products.ProductResponseMapper")
    * def ProductValidator = Java.type("validator.products.ProductValidator")
    * def productId = 1

    Given url baseUrl
    And path "/products/" + productId
    When method get
    Then status 200

    * def mapper = new ProductResponseMapper()
    * def product = mapper.from(response)
    * eval ProductValidator.validate(product)
