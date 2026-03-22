package validator.products

import domain.Product
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

object ProductValidator {

    @JvmStatic
    fun validate(product: Product) {
        assertNotNull(product.id, "Product id should not be null")

        assertTrue(
            product.title.isNotBlank(),
            "Product title should not be blank"
        )

        assertTrue(
            product.price >= 0,
            "Product price should be greater than or equal to 0 but was ${product.price}"
        )

        assertTrue(
            product.description.isNotBlank(),
            "Product description should not be blank"
        )

        assertTrue(
            product.category.isNotBlank(),
            "Product category should not be blank"
        )

        assertTrue(
            product.image.isNotBlank(),
            "Product image should not be blank"
        )
    }

    @JvmStatic
    fun validateAgainstExpected(actualProduct: Product, expectedProduct: Product) {

        assertNotNull(
            actualProduct.id,
            "Actual product id should not be null"
        )

        assertEquals(
            expectedProduct.title,
            actualProduct.title,
            "Product title does not match expected value"
        )

        assertEquals(
            expectedProduct.description,
            actualProduct.description,
            "Product description does not match expected value"
        )

        assertEquals(
            expectedProduct.price,
            actualProduct.price,
            "Product price does not match expected value. Expected ${expectedProduct.price} but was ${actualProduct.price}"
        )

        assertEquals(
            expectedProduct.category,
            actualProduct.category,
            "Product category does not match expected value"
        )

        assertEquals(
            expectedProduct.image,
            actualProduct.image,
            "Product image does not match expected value"
        )
    }

    @JvmStatic
    fun validateList(products: List<Product>) {

        assertTrue(
            products.isNotEmpty(),
            "Product list should not be empty"
        )

        products.forEach { product ->
            validate(product)
        }
    }
}