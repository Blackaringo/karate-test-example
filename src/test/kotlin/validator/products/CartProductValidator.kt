package validator.products

import domain.CartProduct
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

object CartProductValidator {

    @JvmStatic
    fun validate(cartProduct: CartProduct) {

        assertNotNull(
            cartProduct.productId,
            "CartProduct productId should not be null"
        )

        assertNotNull(
            cartProduct.quantity,
            "CartProduct quantity should not be null"
        )

        assertTrue(
            cartProduct.quantity > 0,
            "CartProduct quantity should be greater than 0 but was ${cartProduct.quantity}"
        )
    }

    @JvmStatic
    fun validateList(cartProductList: List<CartProduct>) {

        assertTrue(
            cartProductList.isNotEmpty(),
            "CartProduct list should not be empty"
        )

        cartProductList.forEach { cartProduct ->
            validate(cartProduct)
        }
    }

    @JvmStatic
    fun validateAgainstExpected(cartProduct: CartProduct, expectedCartProduct: CartProduct) {

        assertTrue(
            cartProduct.productId == expectedCartProduct.productId,
            "CartProduct productId mismatch. Expected ${expectedCartProduct.productId} but was ${cartProduct.productId}"
        )

        assertTrue(
            cartProduct.quantity == expectedCartProduct.quantity,
            "CartProduct quantity mismatch. Expected ${expectedCartProduct.quantity} but was ${cartProduct.quantity}"
        )
    }
}