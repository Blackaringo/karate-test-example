package response.products

import domain.Product

class ProductResponseMapper {

    fun fromList(response: List<Map<String, Any>>): List<Product> {
        return response.map { from(it) }
    }

    fun from(response: Map<String, Any>): Product {
        println("Mi response es: "+response)
        return Product(
            id = (response["id"] as Number).toInt(),
            title = response["title"] as String,
            price = (response["price"] as Number).toFloat(),
            description = response["description"] as String,
            category = response["category"] as String,
            image = response["image"] as String,
        )
    }
}