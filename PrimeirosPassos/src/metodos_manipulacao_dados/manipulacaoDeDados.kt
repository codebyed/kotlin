package metodos_manipulacao_dados

data class Pessoa(
    val nomeCompleto: String,
    val email: String,
    val city: String
)

val pessoas = listOf(
    Pessoa(
        "ed",
        "edu@edu",
        "Camaçari"
    ),
    Pessoa(
        "X",
        "edu@edu",
        "Salvador"
    ),
)

fun main() {
    println(pessoas)
    println(pessoas[0].nomeCompleto)
    println(pessoas[0].city)

    println(pessoas.map { pessoa ->
        if (pessoa.city == "Camaçari") "camaçariense" else "blé"
    })

    println(pessoas.count())

    println(pessoas.find { pessoa -> pessoa.city == "Salvador" })

    val listOfNumbers = listOf(10, 20, 30, 40, 50, 60, 70, 80, 90, 100)
    println(listOfNumbers.all { num -> num != 0 })
    println(listOfNumbers.none { num -> num < 10 })
    println(listOfNumbers.any { num -> num == -90 })

    pessoas.forEach { (fullname, email) -> println("Nome: $fullname, Email: $email") }

    val grade = listOf(4, 5, 6, 7)

    var result = grade.map {
        when {
            it >= 7 -> "Aprovado"
            it < 7 && it != 0 -> "Reprovado"
            else -> "Inválido"
        }
    }
    println(result)
}