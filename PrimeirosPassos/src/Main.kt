/*import java*/
import java.util.Scanner

fun main() {
        println("Digite seu nome ");
        val nome = readln()

        println("Nome: $nome");
        println("Informe sua idade: ");

        val reader = Scanner(System.`in`);
        val idade = reader.nextInt();

        print("Nome: $nome Idade: $idade");
}