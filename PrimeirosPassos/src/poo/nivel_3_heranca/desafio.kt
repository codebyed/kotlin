package poo.nivel_3_heranca

class Cliente(val nome: String, val cpf: String)

open class Conta(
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

    open fun sacar(valor: Double) {
        require(valor > 0) {
            "Saque inválido: R$ ${"%.2f".format(valor)}. O valor deve ser maior que zero."
        }
        require(valor <= saldo) {
            "Saldo insuficiente: saldo atual é R$ ${"%.2f".format(saldo)} e o saque é de R$ ${"%.2f".format(valor)}."
        }
        debitar(valor)
    }

    protected fun debitar(valor: Double) {
        saldo -= valor
    }

    protected fun creditar(valor: Double) {
        saldo += valor
    }

    fun exibir_extrato() {
        println("=== Extrato da conta $numero ===")
        println("Titular: ${titular.nome} (CPF: ${titular.cpf})")
        println("Número: $numero")
        println("Saldo: R$ ${"%.2f".format(saldo)}")
    }
}

class ContaCorrente(
    numero: String,
    titular: Cliente,
    val limiteChequeEspecial: Double = 0.0
) : Conta(numero, titular) {

    override fun sacar(valor: Double) {
        require(valor > 0) {
            "Saque inválido: R$ ${"%.2f".format(valor)}. O valor deve ser maior que zero."
        }
        val limiteTotal = get_saldo() + limiteChequeEspecial
        require(valor <= limiteTotal) {
            "Saque acima do limite: saldo R$ ${"%.2f".format(get_saldo())} + cheque especial R$ ${"%.2f".format(limiteChequeEspecial)} = R$ ${"%.2f".format(limiteTotal)}."
        }
        debitar(valor)
    }
}

class ContaPoupanca(
    numero: String,
    titular: Cliente
) : Conta(numero, titular) {

    override fun sacar(valor: Double) {
        require(valor > 0) {
            "Saque inválido: R$ ${"%.2f".format(valor)}. O valor deve ser maior que zero."
        }
        require(valor <= get_saldo()) {
            "A conta poupança não permite saque acima do saldo (R$ ${"%.2f".format(get_saldo())})."
        }
        debitar(valor)
    }

    fun render_juros(taxa: Double) {
        require(taxa > 0) {
            "Taxa de juros inválida: $taxa. O valor deve ser maior que zero."
        }
        val juros = get_saldo() * taxa
        creditar(juros)
        println("Juros aplicados: R$ ${"%.2f".format(juros)} (taxa de ${"%.2f".format(taxa * 100)}%)")
    }
}

fun main() {
    println("=== Nível 3: Herança ===")
    println()

    val cliente1 = Cliente("Maria Silva", "123.456.789-00")
    val cliente2 = Cliente("João Souza", "987.654.321-00")

    val corrente = ContaCorrente("001", cliente1, limiteChequeEspecial = 100.0)
    val poupanca = ContaPoupanca("002", cliente2)

    corrente.depositar(500.0)
    corrente.sacar(550.0)
    println("Conta corrente após saque com cheque especial: R$ ${"%.2f".format(corrente.get_saldo())}")
    println()

    poupanca.depositar(1_000.0)
    poupanca.render_juros(0.01)
    println("Conta poupança após rendimento: R$ ${"%.2f".format(poupanca.get_saldo())}")
    println()

    try {
        poupanca.sacar(1_500.0)
    } catch (e: IllegalArgumentException) {
        println("Saque rejeitado na poupança: ${e.message}")
    }

    println()
    corrente.exibir_extrato()
    println()
    poupanca.exibir_extrato()
}
