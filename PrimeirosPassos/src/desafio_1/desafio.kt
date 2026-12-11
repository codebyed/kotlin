package desafio_1

// RF01: guarda nome, preço unitário e quantidade.
private data class ProdutoCaixa(
    val nome: String,
    val precoUnitario: Double,
    val quantidade: Int
)

fun main() {
    val itens = listOf(
        ProdutoCaixa("Arroz", 12.50, 4),
        ProdutoCaixa("Feijão", 8.00, 2),
        ProdutoCaixa("Óleo", 7.50, 3)
    )

    var totalCompra = 0.0

    println("=== Resumo da compra ===")
    for (item in itens) {
        // RF02: preço vezes quantidade.
        val totalItem = item.precoUnitario * item.quantidade

        // RF03: vai somando cada item no total.
        totalCompra += totalItem

        // RF04: mostra produto, quantidade, preço unitário e total.
        println(
            "${item.nome} - qtd: ${item.quantidade} - unit: R$ ${"%.2f".format(item.precoUnitario)} - total: R$ ${"%.2f".format(totalItem)}"
        )
    }

    println("Total da compra: R$ ${"%.2f".format(totalCompra)}")
}
