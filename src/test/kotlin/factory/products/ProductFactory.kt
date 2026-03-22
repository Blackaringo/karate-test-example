package factory.products

import domain.Product

object ProductFactory {
    @JvmStatic
    fun defaultProduct(): Product {
        return Product(
            0,
            "Mouse Gamer",
            20.99F,
            "Mouse gamer for playing videogames",
            "PC Accesories",
            "http://example.com"
        )
    }

    @JvmStatic
    fun updatedProduct(id: Int): Product {
        return Product(
            id = id,
            title = "Updated Title",
            price = 99.9f,
            description = "Updated Description",
            category = "Updated Category",
            image = "https://example.com/updated.jpg"
        )
    }
}