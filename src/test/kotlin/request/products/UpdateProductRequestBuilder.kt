package request.products

import domain.Product

class UpdateProductRequestBuilder {
    fun build(product: Product): Map<String, Any?> {
        return mapOf(
            "title" to product.title,
            "price" to product.price,
            "description" to product.description,
            "category" to product.category,
            "image" to product.image
        )
    }
}