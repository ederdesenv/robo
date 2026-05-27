interface AcaoPersonalizada {
    fun executar()
}
// classe base
open class Marciano {
    open fun responda(frase: String?): String {
        if (frase.isNullOrBlank()) return "Não me incomode"
        val fraseTrim = frase.trim()
        val ehPergunta = fraseTrim.endsWith("?")
        val contemEu = fraseTrim.contains("eu", ignoreCase = true)
        val ehGrito = fraseTrim == fraseTrim.uppercase() && fraseTrim.any { it.isLetter() }
        return when {
            ehPergunta && ehGrito -> "Relaxa, eu sei o que estou fazendo!"
            ehPergunta            -> "Certamente"
            ehGrito               -> "Opa! Calma aí!"
            contemEu              -> "A responsabilidade é sua"
            else                  -> "Tudo bem, como quiser"
        }
    }
}
// classe Marciano Avançado herda de Marciano
open class MarcianoAvancado : Marciano() {
    open fun responda(operacao: String, a: Double, b: Double): String {
        val resultado = when (operacao.lowercase()) {
            "some"        -> a + b
            "subtraia"    -> a - b
            "multiplique" -> a * b
            "divida"      -> if (b != 0.0) a / b else return "Não posso dividir por zero!"
            else          -> return super.responda(operacao)
        }
        return "Essa eu sei: $resultado"
    }
}

class MostrarMensagem : AcaoPersonalizada {
    override fun executar() {
        println("✨ Ação personalizada: 'Nunca desista dos seus sonhos!' ✨")
    }
}

// classe Marciano Avançado herda de Marciano
class MarcianoPremium(private val acao: AcaoPersonalizada) : MarcianoAvancado() {

    // Sobrescreve resposta de frase: adiciona verificação de "agir"
    override fun responda(frase: String?): String {
        if (frase.isNullOrBlank()) return super.responda(frase)
        if (frase.contains("agir", ignoreCase = true)) {
            acao.executar()
            return "É pra já!"
        }
        return super.responda(frase)
    }

    // Sobrescreve resposta matemática: verifica "agir" na operação antes de calcular
    override fun responda(operacao: String, a: Double, b: Double): String {
        if (operacao.contains("agir", ignoreCase = true)) {
            acao.executar()
            return "É pra já!"
        }
        return super.responda(operacao, a, b)
    }
}

fun menuRobo(): Int {
    println("\n=== Escolha o robô ===")
    println("1 - Marciano (básico)")
    println("2 - MarcianoAvancado (operações matemáticas)")
    println("3 - MarcianoPremium (básico + matemática + ações)")
    print("Opção: ")
    return readLine()?.trim()?.toIntOrNull() ?: 1
}

fun interagirMarciano(marciano: Marciano) {
    println("\n[Marciano básico] Digite 'TROCAR' para mudar de robô, 'FIM' para sair.")
    while (true) {
        print("Você: ")
        val entrada = readLine()
        when {
            entrada.equals("FIM", ignoreCase = true)    -> { println("Marciano: Até mais!"); return }
            entrada.equals("TROCAR", ignoreCase = true) -> return
            else -> println("Marciano: ${marciano.responda(entrada)}")
        }
    }
}

fun interagirAvancado(marciano: MarcianoAvancado) {
    println("\n[MarcianoAvancado] Formato: <operacao> <a> <b>")
    println("Operações: some | subtraia | multiplique | divida")
    println("Digite 'TROCAR' para mudar de robô, 'FIM' para sair.")
    while (true) {
        print("Você: ")
        val entrada = readLine()?.trim() ?: ""
        when {
            entrada.equals("FIM", ignoreCase = true)    -> { println("Marciano: Até mais!"); return }
            entrada.equals("TROCAR", ignoreCase = true) -> return
            else -> {
                val partes = entrada.split(" ")
                if (partes.size == 3) {
                    val a = partes[1].toDoubleOrNull()
                    val b = partes[2].toDoubleOrNull()
                    if (a != null && b != null) {
                        println("Marciano: ${marciano.responda(partes[0], a, b)}")
                        continue
                    }
                }
                println("Marciano: ${marciano.responda(entrada)}")
                println("(Dica: use o formato  <operacao> <a> <b>  ex: some 10 5)")
            }
        }
    }
}

// Agora reutiliza interagirAvancado, pois MarcianoPremium é um MarcianoAvancado
fun interagirPremium(marciano: MarcianoPremium) {
    println("\n[MarcianoPremium] Formato: <operacao> <a> <b> ou frases livres.")
    println("Operações: some | subtraia | multiplique | divida")
    println("Diga 'agir' em qualquer mensagem para acionar a ação especial.")
    println("Digite 'TROCAR' para mudar de robô, 'FIM' para sair.")
    while (true) {
        print("Você: ")
        val entrada = readLine()?.trim() ?: ""
        when {
            entrada.equals("FIM", ignoreCase = true)    -> { println("Marciano: Até mais!"); return }
            entrada.equals("TROCAR", ignoreCase = true) -> return
            else -> {
                val partes = entrada.split(" ")
                if (partes.size == 3) {
                    val a = partes[1].toDoubleOrNull()
                    val b = partes[2].toDoubleOrNull()
                    if (a != null && b != null) {
                        println("Marciano: ${marciano.responda(partes[0], a, b)}")
                        continue
                    }
                }
                println("Marciano: ${marciano.responda(entrada)}")
            }
        }
    }
}

fun main() {
    val basico   = Marciano()
    val avancado = MarcianoAvancado()
    val premium  = MarcianoPremium(MostrarMensagem())

    println("=== Bem-vindo ao mundo dos robôs Marcianos! ===")
    while (true) {
        when (menuRobo()) {
            1 -> interagirMarciano(basico)
            2 -> interagirAvancado(avancado)
            3 -> interagirPremium(premium)
            else -> println("Opção inválida.")
        }
    }
}