package com.practice.marketplace

fun main() {
    //  Створюємо список доступних товарів
    val products = listOf(
        Product(1, "Book", 9.99),
        Product(2, "Laptop", 799.0),
        Product(3, "Phone", 499.0),
        Product(4, "Headphones", 59.99),
        Product(5, "Keyboard", 39.50)
    )

    val cart = Cart()
    val addAction = AddProductAction()
    val removeAction = RemoveProductAction()
    val viewAction = ViewCartAction()

    while (true) {
        println("\n=== Marketplace ===")
        println("+----+-------------+--------+")
        println("| ID | Product     | Price  |")
        println("+----+-------------+--------+")
        for (p in products) {
            println("| %-2d | %-11s | $%-6.2f |".format(p.id, p.name, p.price))
        }
        println("+----+-------------+--------+")
        println("Choose action: add <id>, remove <id>, view, exit")

        val input = readLine()?.trim() ?: continue
        if (input.equals("exit", ignoreCase = true)) break

        when {
            input.startsWith("add") -> {
                val id = input.split(" ").getOrNull(1)?.toIntOrNull()
                val product = products.find { it.id == id }
                if (product != null) {
                    addAction.execute(cart, product)
                } else {
                    println("Product not found.")
                }
            }

            input.startsWith("remove") -> {
                val id = input.split(" ").getOrNull(1)?.toIntOrNull()
                val product = products.find { it.id == id }
                if (product != null) {
                    removeAction.execute(cart, product)
                } else {
                    println("Product not found.")
                }
            }

            input.equals("view", ignoreCase = true) -> {
                viewAction.execute(cart)
            }

            else -> println("Invalid command. Try again.")
        }
    }

    println("Exiting Marketplace. Goodbye!")
}

