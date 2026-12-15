package poo.nivel_4_polimorfismo

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

private val FORMATADOR = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")

class Cliente(val nome: String, val cpf: String)

class Transacao(
    val tipo: String,
    val valor: Double,
    val dataHora: LocalDateTime = LocalDateTime.now()
)

enum class TipoConta {
    CORRENTE,
    POUPANCA
}

open class Conta(
    val numero: String,
    val titular: Cliente,
    private var saldo: Double = 0.0
) {
    private val transacoes = mutableListOf<Transacao>()

    fun get_saldo(): Double = saldo

    fun get_transacoes(): List<Transacao> = transacoes.toList()

    fun depositar(valor: Double) {
        require(valor > 0) {
            "Depósito inválido: R$ ${"%.2f".format(valor)}. O valor deve ser maior que zero."
        }
        creditar(valor)
        registrar("DEPÓSITO", valor)
    }

    open fun sacar(valor: Double) {
        require(valor > 0) {
            "Saque inválido: R$ ${"%.2f".format(valor)}. O valor deve ser maior que zero."
        }
        require(valor <= saldo) {
            "Saldo insuficiente: saldo atual é R$ ${"%.2f".format(saldo)} e o saque é de R$ ${"%.2f".format(valor)}."
        }
        debitar(valor)
        registrar("SAQUE", valor)
    }

    fun receber_transferencia(valor: Double) {
        require(valor > 0) {
            "Transferência inválida: R$ ${"%.2f".format(valor)}. O valor deve ser maior que zero."
        }
        creditar(valor)
        registrar("TRANSFERÊNCIA", valor)
    }

    protected fun debitar(valor: Double) {
        saldo -= valor
    }

    protected fun creditar(valor: Double) {
        saldo += valor
    }

    protected fun registrar(tipo: String, valor: Double) {
        transacoes += Transacao(tipo, valor)
    }

    fun exibir_extrato() {
        println("=== Extrato da conta $numero ===")
        println("Titular: ${titular.nome} (CPF: ${titular.cpf})")
        println("Saldo atual: R$ ${"%.2f".format(saldo)}")
        if (transacoes.isEmpty()) {
            println("Nenhuma movimentação registrada.")
            return
        }
        println("Movimentações:")
        for (transacao in transacoes) {
            println(
                "  ${transacao.dataHora.format(FORMATADOR)} | ${transacao.tipo} | R$ ${"%.2f".format(transacao.valor)}"
            )
        }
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
        registrar("SAQUE", valor)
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
        registrar("SAQUE", valor)
    }

    fun render_juros(taxa: Double) {
        require(taxa > 0) {
            "Taxa de juros inválida: $taxa. O valor deve ser maior que zero."
        }
        val juros = get_saldo() * taxa
        creditar(juros)
        registrar("RENDIMENTO", juros)
    }
}

class Banco {
    private val contas = mutableListOf<Conta>()

    fun abrir_conta(numero: String, titular: Cliente, tipo: TipoConta = TipoConta.CORRENTE): Conta {
        val conta = when (tipo) {
            TipoConta.CORRENTE -> ContaCorrente(numero, titular)
            TipoConta.POUPANCA -> ContaPoupanca(numero, titular)
        }
        registrarConta(conta)
        return conta
    }

    fun abrir_conta_corrente(numero: String, titular: Cliente, limiteChequeEspecial: Double = 0.0): ContaCorrente {
        val conta = ContaCorrente(numero, titular, limiteChequeEspecial)
        registrarConta(conta)
        return conta
    }

    fun abrir_conta_poupanca(numero: String, titular: Cliente): ContaPoupanca {
        val conta = ContaPoupanca(numero, titular)
        registrarConta(conta)
        return conta
    }

    fun buscar_conta(numero: String): Conta? = contas.firstOrNull { it.numero == numero }

    fun listar_contas(): List<Conta> = contas.toList()

    fun transferir(origem: Conta, destino: Conta, valor: Double) {
        require(origem !== destino) {
            "A conta de origem e a de destino não podem ser a mesma."
        }
        require(valor > 0) {
            "Transferência inválida: R$ ${"%.2f".format(valor)}. O valor deve ser maior que zero."
        }
        origem.sacar(valor)
        destino.receber_transferencia(valor)
    }

    private fun registrarConta(conta: Conta) {
        require(buscar_conta(conta.numero) == null) {
            "Já existe uma conta com o número ${conta.numero}."
        }
        contas += conta
    }
}

fun main() {
    println("=== Nível 4: Polimorfismo, composição e histórico ===")
    println()

    val cliente1 = Cliente("Maria Silva", "123.456.789-00")
    val cliente2 = Cliente("João Souza", "987.654.321-00")

    val banco = Banco()
    val corrente = banco.abrir_conta_corrente("1001", cliente1, limiteChequeEspecial = 200.0)
    val poupanca = banco.abrir_conta_poupanca("1002", cliente2)

    corrente.depositar(1_000.0)
    poupanca.depositar(500.0)
    poupanca.render_juros(0.01)

    banco.transferir(corrente, poupanca, 200.0)
    println("Transferência de R\$ 200,00 concluída entre as contas 1001 e 1002.")
    println()

    val contas: List<Conta> = listOf(corrente, poupanca)
    for (conta in contas) {
        try {
            conta.sacar(800.0)
            println("${conta.numero} (${conta::class.simpleName}): saque de R\$ 800,00 realizado. Saldo: R$ ${"%.2f".format(conta.get_saldo())}")
        } catch (e: IllegalArgumentException) {
            println("${conta.numero} (${conta::class.simpleName}): saque de R\$ 800,00 recusado — ${e.message}")
        }
    }
    println()

    corrente.sacar(150.0)
    println("Conta corrente usando o cheque especial: R$ ${"%.2f".format(corrente.get_saldo())}")
    println()

    val encontrada = banco.buscar_conta("1002")
    println("Conta 1002 encontrada: ${encontrada?.titular?.nome}")
    println("Conta 9999 encontrada: ${banco.buscar_conta("9999")}")
    println()

    corrente.exibir_extrato()
    println()
    poupanca.exibir_extrato()
}
