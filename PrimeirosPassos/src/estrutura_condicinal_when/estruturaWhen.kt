package estrutura_condicinal_when

fun main () {
    var y = 150

    val resultado = when (y) {
        in 1 .. 100 -> "Entre 1 a 100"
        in 101..150 -> "Entre 10 a 150"
        else -> "Não está em um intervalo observado"
    }
    println(resultado)
}