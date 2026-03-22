package response.carts

import domain.Cart
import domain.CartProduct
import domain.Product
import response.products.CartProductResponseMapper
import response.products.ProductResponseMapper


class CartResponseMapper {

    private val cartProductMapper = CartProductResponseMapper()

    fun fromList(response: List<Map<String, Any>>): List<Cart> {
        return response.map { from(it) }
    }

    fun from(response: Map<String, Any>): Cart {

        val products: List<CartProduct> = cartProductMapper.fromList(
            response["products"] as List<Map<String, Any>>
        )

        return Cart(
            id = (response["id"] as Number).toInt(),
            userId = (response["userId"] as Number).toInt(),
            products = products
        )
    }
}