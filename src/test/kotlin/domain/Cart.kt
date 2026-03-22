package domain

data class Cart(
    val id: Int,
    val userId: Int,
    val products: List<CartProduct>
)
