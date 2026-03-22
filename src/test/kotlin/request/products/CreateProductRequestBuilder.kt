package request.products

import domain.Product

class CreateProductRequestBuilder {
        fun build(product: Product): Map<String, Any> {
            return mapOf<String, Any>(
                "id" to product.id,
                "title" to product.title,
                "price" to product.price,
                "description" to product.description,
                "category" to product.category,
                "image" to product.image,
            )
        }
    }
