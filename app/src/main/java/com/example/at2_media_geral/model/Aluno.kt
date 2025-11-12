package com.example.at2_media_geral.model

/**
 * Data class que representa um Aluno com suas notas e métodos de cálculo
 * Utiliza POO e MutableList para gerenciar as notas parciais
 */
data class Aluno(
    val nome: String = "",
    val notas: MutableList<Double> = mutableListOf(0.0, 0.0, 0.0)
) {
    /**
     * Calcula a média aritmética das três notas (TP1, TP2, TP3)
     * @return Double representando a média geral
     */
    fun calcularMediaGeral(): Double {
        return if (notas.isNotEmpty()) {
            notas.sum() / notas.size
        } else {
            0.0
        }
    }

    /**
     * Determina o status do aluno baseado na média geral
     * @return String com o status: "Reprovado", "Aprovado" ou "Ótimo Aproveitamento"
     */
    fun obterStatus(): String {
        val media = calcularMediaGeral()
        return when {
            media < 6.0 -> "Reprovado"
            media in 6.0..9.0 -> "Aprovado"
            else -> "Ótimo Aproveitamento"
        }
    }

    /**
     * Obtém a cor associada ao status do aluno
     * @return String com o nome da cor
     */
    fun obterCorStatus(): String {
        val media = calcularMediaGeral()
        return when {
            media < 6.0 -> "Red"
            media in 6.0..9.0 -> "Green"
            else -> "Blue"
        }
    }
}
