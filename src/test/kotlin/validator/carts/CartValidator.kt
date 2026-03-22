package validator.carts

import domain.Cart
import validator.products.CartProductValidator
import validator.products.ProductValidator
import kotlin.test.*


object CartValidator {

    @JvmStatic
    fun validate(cart: Cart) {
        assertNotNull(cart.id)
        assertNotNull(cart.userId)

        assertTrue(cart.products.isNotEmpty(), "Cart must contain products")

        CartProductValidator.validateList(cart.products)
    }

    @JvmStatic
    fun validateAgainstExpected(actualCart: Cart, expectedCart: Cart) {
        assertNotNull(actualCart.id)
        assertNotNull(actualCart.userId)

        actualCart.products.zip(expectedCart.products).forEach { (actualProduct, expectedProduct) ->
            CartProductValidator.validateAgainstExpected(actualProduct, expectedProduct)
        }

    }

    @JvmStatic
    fun validateList(carts: List<Cart>) {

        assertTrue(carts.isNotEmpty(), "Cart list should not be empty")

        carts.forEach {
            validate(it)
        }
    }
}