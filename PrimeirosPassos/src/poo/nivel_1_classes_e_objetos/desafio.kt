package poo.nivel_1_classes_e_objetos

class Cliente(val nome: String, val cpf: String)

class Conta(
    val numero: String,
    val titular: Cliente,
    var saldo: Double = 0.0
) {
    fun exibir_extrato() {
        println("=== Extrato da conta $numero ===")
        println("Titular: ${titular.nome} (CPF: ${titular.cpf})")
        println("Número: $numero")
        println("Saldo: R$ ${"%.2f".format(saldo)}")
    }
}

fun main() {
    println("=== Nível 1: Classes e Objetos ===")
    println()

    val cliente1 = Cliente("Maria Silva", "123.456.789-00")
    val cliente2 = Cliente("João Souza", "987.654.321-00")

    val conta1 = Conta("001", cliente1)
    val conta2 = Conta("002", cliente2)

    conta1.exibir_extrato()
    println()
    conta2.exibir_extrato()
}
