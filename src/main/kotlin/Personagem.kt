open class Personagem(
    val nome: String,
    var forca: Int,
    var velocidade: Int,
    var vida: Int
) {

    open fun usarPoder() {
        println("O personagem $nome usou seu poder.")
    }

    open fun atacar(adversario: Personagem) {
        println("\n$nome tentou atacar ${adversario.nome}.")

        if (this.velocidade >= adversario.velocidade) {
            println("$nome foi mais rápido e atacou primeiro!")

            adversario.sofrerDano(this.forca)

            println("${adversario.nome} sofreu ${this.forca} de dano.")
            println("Vida de ${adversario.nome}: ${adversario.vida}")
        } else {
            println("${adversario.nome} foi mais rápido e evitou o ataque!")
        }
    }

    open fun defender(adversario: Personagem) {
        println("\n$nome tentou se defender do ataque de ${adversario.nome}.")

        if (this.velocidade > adversario.forca) {
            println("$nome conseguiu se defender!")
        } else {
            println("$nome não conseguiu se defender e sofreu dano.")
            this.sofrerDano(adversario.forca)
            println("Vida de $nome: $vida")
        }
    }

    open fun sofrerDano(dano: Int) {
        vida -= dano

        if (vida < 0) {
            vida = 0
        }
    }

    fun mostrarStatus() {
        println("\n--- Status de $nome ---")
        println("Força: $forca")
        println("Velocidade: $velocidade")
        println("Vida: $vida")
    }
}

class Guerreiro(
    nome: String,
    forca: Int,
    velocidade: Int,
    vida: Int,
    var defesa: Int
) : Personagem(nome, forca, velocidade, vida) {

    override fun usarPoder() {
        println("$nome ativou sua defesa especial!")
        println("Sempre que sofrer dano, o valor será descontado primeiro da defesa.")
    }

    override fun sofrerDano(dano: Int) {
        var danoRestante = dano

        if (defesa > 0) {
            if (defesa >= danoRestante) {
                defesa -= danoRestante
                danoRestante = 0
            } else {
                danoRestante -= defesa
                defesa = 0
            }
        }

        vida -= danoRestante

        if (vida < 0) {
            vida = 0
        }

        println("Defesa restante de $nome: $defesa")
    }

    fun mostrarStatusGuerreiro() {
        mostrarStatus()
        println("Defesa: $defesa")
    }
}

class Mago(
    nome: String,
    forca: Int,
    velocidade: Int,
    vida: Int,
    var magia: Int
) : Personagem(nome, forca, velocidade, vida) {

    override fun usarPoder() {
        println("$nome usou magia para aumentar sua força e vida!")

        forca += magia
        vida += magia

        println("Força atual de $nome: $forca")
        println("Vida atual de $nome: $vida")
    }

    fun mostrarStatusMago() {
        mostrarStatus()
        println("Magia: $magia")
    }
}

class Ladino(
    nome: String,
    forca: Int,
    velocidade: Int,
    vida: Int,
    var sagacidade: Int
) : Personagem(nome, forca, velocidade, vida) {

    override fun usarPoder() {
        println("$nome usou sua sagacidade no lugar da força!")

        forca = sagacidade

        println("A força de $nome agora é igual à sagacidade: $forca")
    }

    fun mostrarStatusLadino() {
        mostrarStatus()
        println("Sagacidade: $sagacidade")
    }
}