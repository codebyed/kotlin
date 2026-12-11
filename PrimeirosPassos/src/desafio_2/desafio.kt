package desafio_2

// RF01: guarda a placa e a quantidade de horas inteiras.
private data class VeiculoEstacionado(
    val placa: String,
    val horas: Int
)

fun main() {
    val veiculos = listOf(
        VeiculoEstacionado("JPQ-9398", 1),
        VeiculoEstacionado("JLD-0427", 2),
        VeiculoEstacionado("JOX-5464", 3)
    )

    println("=== Cobrança do estacionamento ===")
    for (veiculo in veiculos) {
        // RF04: barra zero ou negativo sem calcular tarifa.
        if (veiculo.horas < 1) {
            println("${veiculo.placa}: tempo inválido (${veiculo.horas}h). Informe pelo menos 1 hora.")
        } else {
            // RF02: 1ª hora vale R$ 10,00 e cada hora extra vale R$ 4,00.
            val horasExtras = veiculo.horas - 1
            val valor = 10.0 + (horasExtras * 4.0)

            // RF03: mostra tempo de permanência e valor a pagar.
            println("${veiculo.placa} (${veiculo.horas}h): R$ ${"%.2f".format(valor)}.")
        }
    }
}