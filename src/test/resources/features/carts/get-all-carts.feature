Feature: Get all carts

  Scenario: Retrieve a list of all available carts.
    * def CartResponseMapper = Java.type("response.carts.CartResponseMapper")
    * def CartValidator = Java.type("validator.carts.CartValidator")

    Given url baseUrl
    And path "/carts"
    When method get
    Then status 200

    * def mapper = new CartResponseMapper()
    * def carts = mapper.fromList(response)
    * eval CartValidator.validateList(carts)