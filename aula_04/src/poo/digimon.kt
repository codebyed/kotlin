package poo

open class Digimon {
    var name: String = ""
    var color: String = ""
    var type: String = ""


    open fun digivolve() {
        println("$name digivolve para .....")
    }

    fun exibirStatus() {
        println("Name: $name \n Color: $color \n Type: $type \n")
    }
}

class Agumon : Digimon() {
    init {
        name = "Agumon"
        color = "Orange"
        type = "Dragon"
    }

    override fun digivolve() {
        println("$name digivolve para ..... GREYMON")
    }

}

class Gabumon : Digimon() {
    init {
        name = "Gabumon"
        color = "Blue"
        type = "Wolf"
    }

    override fun digivolve() {
        println("$name digivolve para ..... Garurumon")
    }
}
    fun main (){
    val Digimons: List<Digimon> = listOf(Agumon(), Gabumon())

        for (digimon in Digimons) {
            digimon.digivolve()
            digimon.exibirStatus()
        }
    }
