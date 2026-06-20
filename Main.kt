// THE PASSWORD OVERLORD
// Motor de validação de senhas usando POO + Lambdas (Kotlin)

// 1. Data class que encapsula cada requisito de segurança
data class Requisito(
    val mensagemErro: String,
    val validacao: (String) -> Boolean
)

// Função auxiliar: verifica se a senha contém pelo menos um emoji
fun temEmoji(senha: String): Boolean {
    return senha.codePoints().anyMatch { c ->
        (c in 0x2600..0x27BF) ||   // símbolos diversos e dingbats (ex: ❄ ☀)
        (c in 0x1F000..0x1FAFF) || // emojis modernos
        (c in 0x2190..0x21FF)      // setas
    }
}

fun main() {
    // 2. Lista centralizada de requisitos (Engine de Validação)
    val listaDeRegras = listOf(
        // --- Regras obrigatórias ---
        Requisito("Mínimo de 5 caracteres") { it.length >= 5 },
        Requisito("Deve conter pelo menos uma letra maiúscula") { it.any { c -> c.isUpperCase() } },
        Requisito("Deve conter pelo menos um número") { it.any { c -> c.isDigit() } },
        Requisito("Deve conter a palavra 'satc'") { it.contains("satc", ignoreCase = true) },
        Requisito("Deve conter o ano do Hexa (2026)") { it.contains("2026") },
        Requisito("Deve conter pelo menos um emoji (ex: ❄)") { temEmoji(it) },

        // --- 3 criações extras ---
        // Extra 1: o dia de hoje (20) em algarismos romanos
        Requisito("Deve conter o dia de hoje em algarismos romanos (XX)") { it.contains("XX") },
        // Extra 2: a soma dos dígitos numéricos deve ser pelo menos 20
        Requisito("A soma dos números deve ser pelo menos 20") {
            it.filter { c -> c.isDigit() }.sumOf { c -> c.digitToInt() } >= 20
        },
        // Extra 3: deve conter um caractere especial
        Requisito("Deve conter um caractere especial (!@#\$%&*)") {
            it.any { c -> c in "!@#\$%&*" }
        }
    )

    var senhaAprovada = false

    // 3. Loop de tentativa e erro
    do {
        println("\nDigite sua senha:")
        val entrada = readLine() ?: "" // Null Safety com operador Elvis

        var erroEncontrado: String? = null

        // Percorre as regras e para no primeiro erro
        for (regra in listaDeRegras) {
            if (!regra.validacao(entrada)) {
                erroEncontrado = regra.mensagemErro
                break
            }
        }

        if (erroEncontrado != null) {
            println("❌ ERRO: $erroEncontrado")
        } else {
            println("✅ SUCESSO! Senha aceite pelo Overlord.")
            senhaAprovada = true
        }
    } while (!senhaAprovada)
}
