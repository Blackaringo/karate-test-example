Feature: Update product

  Scenario: Update product successfully

    * def ProductFactory = Java.type("factory.products.ProductFactory")
    * def UpdateProductRequestBuilder = Java.type("request.products.UpdateProductRequestBuilder")
    * def ProductResponseMapper = Java.type("response.products.ProductResponseMapper")
    * def ProductValidator = Java.type("validator.products.ProductValidator")

    * def productId = 1
    * def updatedProduct = ProductFactory.updatedProduct(productId)

    * def builder = new UpdateProductRequestBuilder()
    * def requestBody = builder.build(updatedProduct)

    Given url baseUrl
    And path "/products", productId
    And request requestBody
    When method put
    Then status 200

    * def mapper = new ProductResponseMapper()
    * def responseProduct = mapper.from(response)

    * eval ProductValidator.validateAgainstExpected(responseProduct, updatedProduct)