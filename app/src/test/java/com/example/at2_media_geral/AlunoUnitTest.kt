package com.example.at2_media_geral

import com.example.at2_media_geral.model.Aluno
import org.junit.Test
import org.junit.Assert.*

/**
 * Testes unitários para a classe Aluno
 * Demonstra o funcionamento da lógica de negócio com POO
 */
class AlunoUnitTest {

    @Test
    fun `teste calculo media - aluno reprovado`() {
        // Arrange
        val notas = mutableListOf(5.0, 4.5, 5.5)
        val aluno = Aluno(nome = "João Silva", notas = notas)

        // Act
        val media = aluno.calcularMediaGeral()
        val status = aluno.obterStatus()

        // Assert
        assertEquals(5.0, media, 0.01)
        assertEquals("Reprovado", status)
    }

    @Test
    fun `teste calculo media - aluno aprovado`() {
        // Arrange
        val notas = mutableListOf(7.0, 8.0, 7.5)
        val aluno = Aluno(nome = "Maria Santos", notas = notas)

        // Act
        val media = aluno.calcularMediaGeral()
        val status = aluno.obterStatus()

        // Assert
        assertEquals(7.5, media, 0.01)
        assertEquals("Aprovado", status)
    }

    @Test
    fun `teste calculo media - otimo aproveitamento`() {
        // Arrange
        val notas = mutableListOf(9.5, 10.0, 9.8)
        val aluno = Aluno(nome = "Pedro Costa", notas = notas)

        // Act
        val media = aluno.calcularMediaGeral()
        val status = aluno.obterStatus()

        // Assert
        assertEquals(9.77, media, 0.01)
        assertEquals("Ótimo Aproveitamento", status)
    }

    @Test
    fun `teste limite inferior aprovacao - exatamente 6_0`() {
        // Arrange
        val notas = mutableListOf(6.0, 6.0, 6.0)
        val aluno = Aluno(nome = "Ana Paula", notas = notas)

        // Act
        val media = aluno.calcularMediaGeral()
        val status = aluno.obterStatus()

        // Assert
        assertEquals(6.0, media, 0.01)
        assertEquals("Aprovado", status)
    }

    @Test
    fun `teste limite superior aprovacao - exatamente 9_0`() {
        // Arrange
        val notas = mutableListOf(9.0, 9.0, 9.0)
        val aluno = Aluno(nome = "Carlos Eduardo", notas = notas)

        // Act
        val media = aluno.calcularMediaGeral()
        val status = aluno.obterStatus()

        // Assert
        assertEquals(9.0, media, 0.01)
        assertEquals("Aprovado", status)
    }

    @Test
    fun `teste limite otimo aproveitamento - maior que 9_0`() {
        // Arrange
        val notas = mutableListOf(9.1, 9.2, 9.0)
        val aluno = Aluno(nome = "Fernanda Lima", notas = notas)

        // Act
        val media = aluno.calcularMediaGeral()
        val status = aluno.obterStatus()

        // Assert
        assertEquals(9.1, media, 0.01)
        assertEquals("Ótimo Aproveitamento", status)
    }

    @Test
    fun `teste mutable list - alteracao de notas`() {
        // Arrange
        val aluno = Aluno(nome = "Roberto Alves", notas = mutableListOf(5.0, 5.0, 5.0))
        
        // Act - Primeira média
        val mediaInicial = aluno.calcularMediaGeral()
        val statusInicial = aluno.obterStatus()
        
        // Modificar notas usando MutableList
        aluno.notas[0] = 8.0
        aluno.notas[1] = 9.0
        aluno.notas[2] = 8.5
        
        val mediaFinal = aluno.calcularMediaGeral()
        val statusFinal = aluno.obterStatus()

        // Assert
        assertEquals(5.0, mediaInicial, 0.01)
        assertEquals("Reprovado", statusInicial)
        assertEquals(8.5, mediaFinal, 0.01)
        assertEquals("Aprovado", statusFinal)
    }

    @Test
    fun `teste notas com decimais`() {
        // Arrange
        val notas = mutableListOf(7.75, 8.25, 7.50)
        val aluno = Aluno(nome = "Juliana Ferreira", notas = notas)

        // Act
        val media = aluno.calcularMediaGeral()

        // Assert
        assertEquals(7.83, media, 0.01)
    }

    @Test
    fun `teste cor status - reprovado deve ser vermelho`() {
        // Arrange
        val aluno = Aluno(nome = "Teste", notas = mutableListOf(4.0, 5.0, 5.5))

        // Act
        val cor = aluno.obterCorStatus()

        // Assert
        assertEquals("Red", cor)
    }

    @Test
    fun `teste cor status - aprovado deve ser verde`() {
        // Arrange
        val aluno = Aluno(nome = "Teste", notas = mutableListOf(7.0, 8.0, 7.0))

        // Act
        val cor = aluno.obterCorStatus()

        // Assert
        assertEquals("Green", cor)
    }

    @Test
    fun `teste cor status - otimo deve ser azul`() {
        // Arrange
        val aluno = Aluno(nome = "Teste", notas = mutableListOf(9.5, 10.0, 9.8))

        // Act
        val cor = aluno.obterCorStatus()

        // Assert
        assertEquals("Blue", cor)
    }
}
