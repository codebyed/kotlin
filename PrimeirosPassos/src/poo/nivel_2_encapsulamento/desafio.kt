package poo.nivel_2_encapsulamento

class Cliente(val nome: String, val cpf: String)

class Conta(
    val numero: String,
    val titular: Cliente,
    private var saldo: Double = 0.0
) {
    fun get_saldo(): Double = saldo

    fun depositar(valor: Double) {
        require(valor > 0) {
            "Depósito inválido: R$ ${"%.2f".format(valor)}. O valor deve ser maior que zero."
        }
        saldo += valor
    }

    fun sacar(valor: Double) {
        require(valor > 0) {
            "Saque inválido: R$ ${"%.2f".format(valor)}. O valor deve ser maior que zero."
        }
        require(valor <= saldo) {
            "Saldo insuficiente: saldo atual é R$ ${"%.2f".format(saldo)} e o saque é de R$ ${"%.2f".format(valor)}."
        }
        saldo -= valor
    }

    fun exibir_extrato() {
        println("=== Extrato da conta $numero ===")
        println("Titular: ${titular.nome} (CPF: ${titular.cpf})")
        println("Número: $numero")
        println("Saldo: R$ ${"%.2f".format(saldo)}")
    }
}

fun main() {
    println("=== Nível 2: Encapsulamento e regras de negócio ===")
    println()

    val cliente = Cliente("Maria Silva", "123.456.789-00")
    val conta = Conta("001", cliente)

    try {
        conta.depositar(-50.0)
    } catch (e: IllegalArgumentException) {
        println("Depósito de -R\$ 50,00 rejeitado: ${e.message}")
    }

    conta.depositar(1_000.0)
    println("Após depósito de R\$ 1.000,00: R\$ ${"%.2f".format(conta.get_saldo())}")
    println()

    try {
        conta.sacar(1_500.0)
    } catch (e: IllegalArgumentException) {
        println("Saque de R\$ 1.500,00 rejeitado: ${e.message}")
    }
    println()

    conta.sacar(1_000.0)
    println("Após sacar exatamente o saldo: R\$ ${"%.2f".format(conta.get_saldo())}")

    println()
    conta.exibir_extrato()
}
