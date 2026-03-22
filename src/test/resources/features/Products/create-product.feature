Feature: Create product

  Scenario: Create a product Successfully
    * def ProductFactory = Java.type("factory.products.ProductFactory")
    * def CreateProductRequestBuilder = Java.type("request.products.CreateProductRequestBuilder")
    * def ProductResponseMapper = Java.type("response.products.ProductResponseMapper")
    * def ProductValidator = Java.type("validator.products.ProductValidator")


    * def product = ProductFactory.defaultProduct()
    * def builder = new CreateProductRequestBuilder()
    * def requestBody = builder.build(product)

    Given url baseUrl
    And path "/products"
    And request requestBody
    When method post
    Then status 201

    * def productResponseMapper = new ProductResponseMapper()
    * def responseProduct =  productResponseMapper.from(response)
    * eval ProductValidator.validateAgainstExpected(responseProduct, product)

