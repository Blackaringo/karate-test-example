Feature: Get all products

  Scenario: Get all products successfully

    * def ProductResponseMapper = Java.type("response.products.ProductResponseMapper")
    * def ProductValidator = Java.type("validator.products.ProductValidator")

    Given url baseUrl
    And path "/products"
    When method get
    Then status 200

    * def mapper = new ProductResponseMapper()
    * def products = mapper.fromList(response)

    * eval ProductValidator.validateList(products)