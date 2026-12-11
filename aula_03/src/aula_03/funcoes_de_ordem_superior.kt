package aula_03

fun sum(a: Number, b: Number): Double = a.toDouble() + b.toDouble()
fun subtract(a: Number, b: Number): Double = a.toDouble() - b.toDouble()
fun multiply(a: Number, b: Number): Double = a.toDouble() * b.toDouble()
fun divide(a: Number, b: Number): Double = a.toDouble() / b.toDouble()

fun mathOperation(
    a: Number,
    b: Number,
    operation: (Number, Number) -> Double
): Double = operation(a, b)

fun main() {
    println("Operação soma: ${mathOperation(a = 55, b = 70, operation = ::sum)}")
    println("Operação subtração: ${mathOperation(a = 920, b = 520, operation = ::subtract)}")
    println("Operação multiplicação: ${mathOperation(a = 73, b = 42, operation = ::multiply)}")
    println("Operação divisão: ${"%.2f".format(mathOperation(a = 55.2, b = 4.2, operation = ::divide))}")
    println("Operação divisão inválida: ${mathOperation(a = 55.2, b = 0.0, operation = ::divide)}")
}
