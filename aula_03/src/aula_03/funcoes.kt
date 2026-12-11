package aula_03

package aula_03

fun sum(a: Int, b: Int): Int = a + b
fun subtract(a: Int, b: Int): Int = a - b
fun multiply(a: Int, b: Int) = a * b
fun divide(a: Int, b: Int) = a / b
fun divide(a: Double, b: Double) = a / b

fun main() {
    println("Total  soma: ${sum(a =55, b = 22)}")
    println("Total subtração: ${subtract(a =55, b = 72)}")
    println("Total multiplicação: ${multiply(a =55, b = 72)}")

    println("Total divisão: ${"%.2f".format(divide(a = 55, b = 72))}")

    println(divide ( a = 5.2, b =0.0))
}