package com.example.at2_media_geral.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.at2_media_geral.model.Aluno

/**
 * Tela principal para gerenciamento de notas de múltiplos alunos
 * Implementa State Management com remember e mutableStateOf
 * Gerencia uma lista de alunos usando MutableList
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlunoScreen() {
    // Gerenciamento de Estado usando remember e mutableStateOf
    var nomeAluno by remember { mutableStateOf("") }
    var nota1 by remember { mutableStateOf("") }
    var nota2 by remember { mutableStateOf("") }
    var nota3 by remember { mutableStateOf("") }
    var erroMensagem by remember { mutableStateOf("") }
    
    // Lista de alunos - MutableList para gerenciar múltiplos alunos
    var listaAlunos by remember { mutableStateOf<List<Aluno>>(emptyList()) }
    
    // Estado para controlar qual aba está ativa
    var abaAtiva by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "Gerenciador de Notas - Turma",
                        fontWeight = FontWeight.Bold
                    ) 
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Abas para alternar entre adicionar aluno e ver lista
            TabRow(selectedTabIndex = abaAtiva) {
                Tab(
                    selected = abaAtiva == 0,
                    onClick = { abaAtiva = 0 },
                    text = { Text("Adicionar Aluno") }
                )
                Tab(
                    selected = abaAtiva == 1,
                    onClick = { abaAtiva = 1 },
                    text = { Text("Lista de Alunos (${listaAlunos.size})") }
                )
                Tab(
                    selected = abaAtiva == 2,
                    onClick = { abaAtiva = 2 },
                    text = { Text("Estatísticas") }
                )
            }
            
            // Conteúdo baseado na aba selecionada
            when (abaAtiva) {
                0 -> AdicionarAlunoTab(
                    nomeAluno = nomeAluno,
                    onNomeChange = { nomeAluno = it },
                    nota1 = nota1,
                    onNota1Change = { nota1 = it },
                    nota2 = nota2,
                    onNota2Change = { nota2 = it },
                    nota3 = nota3,
                    onNota3Change = { nota3 = it },
                    erroMensagem = erroMensagem,
                    onAdicionarAluno = {
                        erroMensagem = ""
                        
                        // Validação dos dados
                        if (nomeAluno.isBlank()) {
                            erroMensagem = "Por favor, insira o nome do aluno."
                            return@AdicionarAlunoTab
                        }

                        val n1 = nota1.toDoubleOrNull()
                        val n2 = nota2.toDoubleOrNull()
                        val n3 = nota3.toDoubleOrNull()

                        if (n1 == null || n2 == null || n3 == null) {
                            erroMensagem = "Por favor, insira valores numéricos válidos para todas as notas."
                            return@AdicionarAlunoTab
                        }

                        if (n1 !in 0.0..10.0 || n2 !in 0.0..10.0 || n3 !in 0.0..10.0) {
                            erroMensagem = "As notas devem estar entre 0 e 10."
                            return@AdicionarAlunoTab
                        }

                        // Criar e adicionar aluno à lista
                        val notas = mutableListOf(n1, n2, n3)
                        val novoAluno = Aluno(nome = nomeAluno, notas = notas)
                        listaAlunos = listaAlunos + novoAluno
                        
                        // Limpar campos
                        nomeAluno = ""
                        nota1 = ""
                        nota2 = ""
                        nota3 = ""
                        
                        // Mostrar mensagem de sucesso
                        erroMensagem = "✅ Aluno adicionado com sucesso!"
                    },
                    onLimpar = {
                        nomeAluno = ""
                        nota1 = ""
                        nota2 = ""
                        nota3 = ""
                        erroMensagem = ""
                    }
                )
                1 -> ListaAlunosTab(
                    listaAlunos = listaAlunos,
                    onRemoverAluno = { aluno ->
                        listaAlunos = listaAlunos.filter { it != aluno }
                    },
                    onLimparLista = {
                        listaAlunos = emptyList()
                    }
                )
                2 -> EstatisticasTab(listaAlunos = listaAlunos)
            }
        }
    }
}

/**
 * Aba para adicionar um novo aluno
 */
@Composable
fun AdicionarAlunoTab(
    nomeAluno: String,
    onNomeChange: (String) -> Unit,
    nota1: String,
    onNota1Change: (String) -> Unit,
    nota2: String,
    onNota2Change: (String) -> Unit,
    nota3: String,
    onNota3Change: (String) -> Unit,
    erroMensagem: String,
    onAdicionarAluno: () -> Unit,
    onLimpar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
            // Seção de Cadastro do Aluno
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Cadastro de Aluno",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                OutlinedTextField(
                    value = nomeAluno,
                    onValueChange = onNomeChange,
                    label = { Text("Nome Completo do Aluno") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                }
            }

            // Seção de Lançamento de Notas
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Lançamento de Notas",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                OutlinedTextField(
                    value = nota1,
                    onValueChange = onNota1Change,
                    label = { Text("TP1 (0 a 10)") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )

                OutlinedTextField(
                    value = nota2,
                    onValueChange = onNota2Change,
                    label = { Text("TP2 (0 a 10)") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )

                OutlinedTextField(
                    value = nota3,
                    onValueChange = onNota3Change,
                    label = { Text("TP3 (0 a 10)") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )
                }
            }

        // Mensagem de Erro/Sucesso
        if (erroMensagem.isNotEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (erroMensagem.startsWith("✅")) 
                        MaterialTheme.colorScheme.primaryContainer
                    else 
                        MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Text(
                    text = erroMensagem,
                    color = if (erroMensagem.startsWith("✅"))
                        MaterialTheme.colorScheme.onPrimaryContainer
                    else
                        MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(16.dp),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Botão de Adicionar Aluno
        Button(
            onClick = onAdicionarAluno,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text(
                text = "Adicionar Aluno à Lista",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Botão de Limpar Campos
        OutlinedButton(
            onClick = onLimpar,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = "Limpar Campos",
                fontSize = 16.sp
            )
        }
    }
}

/**
 * Aba para visualizar a lista de alunos cadastrados
 */
@Composable
fun ListaAlunosTab(
    listaAlunos: List<Aluno>,
    onRemoverAluno: (Aluno) -> Unit,
    onLimparLista: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (listaAlunos.isEmpty()) {
            // Estado vazio
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                        tint = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Nenhum aluno cadastrado",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = "Adicione alunos na aba 'Adicionar Aluno'",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            // Botão para limpar toda a lista
            OutlinedButton(
                onClick = onLimparLista,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            ) {
                Text("Limpar Toda a Lista")
            }
            
            // Lista de alunos
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                itemsIndexed(listaAlunos) { index, aluno ->
                    AlunoCard(
                        aluno = aluno,
                        numero = index + 1,
                        onRemover = { onRemoverAluno(aluno) }
                    )
                }
            }
        }
    }
}

/**
 * Card individual para cada aluno na lista
 */
@Composable
fun AlunoCard(
    aluno: Aluno,
    numero: Int,
    onRemover: () -> Unit
) {
    val media = aluno.calcularMediaGeral()
    val status = aluno.obterStatus()
    val corStatus = when (status) {
        "Reprovado" -> Color(0xFFD32F2F)
        "Aprovado" -> Color(0xFF388E3C)
        else -> Color(0xFF1976D2)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "#$numero",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                
                IconButton(onClick = onRemover) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Remover aluno",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
            
            Text(
                text = aluno.nome,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("TP1: ${String.format("%.2f", aluno.notas[0])}", fontSize = 14.sp)
                    Text("TP2: ${String.format("%.2f", aluno.notas[1])}", fontSize = 14.sp)
                    Text("TP3: ${String.format("%.2f", aluno.notas[2])}", fontSize = 14.sp)
                }
                
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "Média",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = String.format("%.2f", media),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = corStatus
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = corStatus.copy(alpha = 0.1f)
                )
            ) {
                Text(
                    text = status,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = corStatus,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                )
            }
        }
    }
}

/**
 * Aba para visualizar estatísticas da turma
 */
@Composable
fun EstatisticasTab(listaAlunos: List<Aluno>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (listaAlunos.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Text(
                    text = "Nenhum dado para exibir estatísticas",
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp)
                )
            }
        } else {
            // Calcular estatísticas
            val medias = listaAlunos.map { it.calcularMediaGeral() }
            val mediaGeral = medias.average()
            val maiorMedia = medias.maxOrNull() ?: 0.0
            val menorMedia = medias.minOrNull() ?: 0.0
            
            val aprovados = listaAlunos.count { it.obterStatus() == "Aprovado" }
            val reprovados = listaAlunos.count { it.obterStatus() == "Reprovado" }
            val otimos = listaAlunos.count { it.obterStatus() == "Ótimo Aproveitamento" }
            
            // Card de visão geral
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "📊 Visão Geral da Turma",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    
                    StatRow("Total de Alunos", listaAlunos.size.toString())
                    StatRow("Média da Turma", String.format("%.2f", mediaGeral))
                    StatRow("Maior Média", String.format("%.2f", maiorMedia))
                    StatRow("Menor Média", String.format("%.2f", menorMedia))
                }
            }
            
            // Card de distribuição por status
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "📈 Distribuição por Status",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    
                    StatusBar("🔵 Ótimo Aproveitamento", otimos, listaAlunos.size, Color(0xFF1976D2))
                    StatusBar("🟢 Aprovado", aprovados, listaAlunos.size, Color(0xFF388E3C))
                    StatusBar("🔴 Reprovado", reprovados, listaAlunos.size, Color(0xFFD32F2F))
                }
            }
            
            // Melhores alunos
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "🏆 Top 3 Alunos",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    
                    val top3 = listaAlunos.sortedByDescending { it.calcularMediaGeral() }.take(3)
                    top3.forEachIndexed { index, aluno ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${index + 1}. ${aluno.nome}",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = String.format("%.2f", aluno.calcularMediaGeral()),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1976D2)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StatRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 16.sp)
        Text(
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun StatusBar(label: String, count: Int, total: Int, color: Color) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, fontSize = 14.sp)
            Text(
                text = "$count (${if (total > 0) (count * 100 / total) else 0}%)",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
        
        LinearProgressIndicator(
            progress = if (total > 0) count.toFloat() / total else 0f,
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .padding(top = 4.dp),
            color = color,
            trackColor = color.copy(alpha = 0.2f)
        )
    }
}


