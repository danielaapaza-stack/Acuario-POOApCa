package acuario


// 1. Interfaz
interface AccionAnimal {
    fun hacerSonido()
}

// 2. Clase Abstracta con propiedad abstracta
abstract class Animal {
    abstract val especie: String
}

// 3. Clases con Herencia e Implementación de Interfaz
class Leon : Animal(), AccionAnimal {
    override val especie = "León"
    override fun hacerSonido() {
        println("El león ruge fuertemente.")
    }
}

class Loro : Animal(), AccionAnimal {
    override val especie = "Loro"
    override fun hacerSonido() {
        println("El loro repite palabras.")
    }
}

// 4. Función principal de consola
fun probarZoologico() {
    val leon = Leon()
    val loro = Loro()

    println("Especie: ${leon.especie}")
    leon.hacerSonido()

    println("Especie: ${loro.especie}")
    loro.hacerSonido()
}