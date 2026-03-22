package response.products

import domain.CartProduct

class CartProductResponseMapper {

    fun from(response: Map<String, Any>): CartProduct {
        return CartProduct(
            (response["productId"] as Number).toInt(),
            (response["quantity"] as Number).toInt(),
        )
    }

    fun fromList(response: List<Map<String, Any>>): List<CartProduct> {
        return response.map{
            from(it)
        }
    }
}