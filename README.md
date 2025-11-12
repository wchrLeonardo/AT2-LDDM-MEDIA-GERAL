# Gerenciador de Notas - Sistema de Avaliação de Alunos

Aplicação Android desenvolvida em **Kotlin** com **Jetpack Compose** e **Programação Orientada a Objetos (POO)** para gerenciamento completo de notas de múltiplos alunos.

## 📋 Sobre o Projeto

Sistema completo para cadastro, visualização e análise de desempenho acadêmico de alunos, permitindo o gerenciamento de uma turma inteira com cálculo automático de médias, classificação por desempenho e estatísticas detalhadas.

### Funcionalidades Principais

- **Cadastro de Alunos**: Adicione quantos alunos desejar com nome e três notas parciais (TP1, TP2, TP3)
- **Cálculo Automático**: Média aritmética calculada automaticamente para cada aluno
- **Avaliação por Status**: Sistema de classificação automática baseado na média:
  - 🔴 **Reprovado** (< 6.0)
  - 🟢 **Aprovado** (6.0 a 9.0)
  - 🔵 **Ótimo Aproveitamento** (> 9.0)
- **Gerenciamento de Lista**: Adicione, remova ou limpe toda a lista de alunos
- **Estatísticas da Turma**: Visão geral com média da turma, distribuição por status e ranking top 3
- **Interface Intuitiva**: Navegação por abas com design moderno e responsivo

## 🛠️ Tecnologias e Arquitetura

### Programação Orientada a Objetos
- **Data Class `Aluno`** com encapsulamento de dados e comportamentos
- Métodos: `calcularMediaGeral()`, `obterStatus()`, `obterCorStatus()`
- Propriedades: `nome: String`, `notas: MutableList<Double>`

### Jetpack Compose & Material Design 3
- Interface 100% declarativa com Compose
- Componentes: `Scaffold`, `TopAppBar`, `TabRow`, `LazyColumn`, `Card`, `TextField`, `Button`
- Design responsivo e moderno com Material 3

### Gerenciamento de Estado Reativo
- State management com `remember` e `mutableStateOf`
- Recomposição automática da UI
- Estados gerenciados: lista de alunos, navegação entre abas, validações

### Estrutura de Dados
- `MutableList<Double>` para armazenar notas de cada aluno
- `List<Aluno>` para gerenciar lista completa da turma
- Operações: adicionar, remover, filtrar e ordenar alunos

## 📱 Interface do Usuário

### 🏠 Navegação por Abas

**Aba 1 - Adicionar Aluno**
- Formulário para cadastro: nome completo + 3 notas
- Validações em tempo real (nome obrigatório, notas entre 0-10)
- Feedback visual de sucesso/erro
- Limpeza automática após adicionar

**Aba 2 - Lista de Alunos**
- Visualização em cards de todos os alunos cadastrados
- Informações por aluno: número, nome, notas, média e status
- Ação de remover individualmente ou limpar lista completa
- Contador dinâmico de alunos
- Scroll suave para listas longas

**Aba 3 - Estatísticas**
- **Visão Geral**: Total de alunos, média da turma, maior e menor média
- **Distribuição**: Gráficos de barra com percentual por status
- **Top 3**: Ranking dos melhores alunos com suas médias

## 🚀 Como Executar

1. Clone ou baixe o projeto
2. Abra no **Android Studio** (versão recomendada: Hedgehog ou superior)
3. Aguarde a sincronização automática do Gradle
4. Execute no emulador ou dispositivo físico (Android 7.0+ / API 24+)

## 📁 Estrutura do Código

```
app/src/main/java/com/example/at2_media_geral/
├── MainActivity.kt           # Activity principal e ponto de entrada
├── model/
│   └── Aluno.kt             # Data class com lógica de negócio
└── ui/
    ├── AlunoScreen.kt       # Componentes Compose e gerenciamento de estado
    └── theme/               # Tema Material Design 3
```

## � Exemplos de Uso

**Cenário**: Professor cadastrando notas da turma
1. Adiciona cada aluno com suas 3 notas na Aba 1
2. Visualiza a lista completa na Aba 2 para verificação
3. Analisa estatísticas gerais na Aba 3
4. Identifica alunos que precisam de atenção (reprovados)
5. Remove ou corrige dados conforme necessário

**Cálculo de Média**: `(TP1 + TP2 + TP3) / 3`

**Validações**: Nome não vazio, notas numéricas válidas entre 0.0 e 10.0

## 📝 Requisitos Técnicos Atendidos

✅ **POO**: Classes e métodos com encapsulamento  
✅ **Jetpack Compose**: UI 100% declarativa  
✅ **State Management**: `remember` + `mutableStateOf`  
✅ **MutableList**: Gerenciamento dinâmico de notas  
✅ **Material Design 3**: Interface moderna e acessível  
✅ **Validações**: Entrada de dados robusta  
✅ **Múltiplos Alunos**: Gerenciamento de lista completa

## 👨‍� Desenvolvedor

**Leonardo Wicher L. Ferreira**

Projeto desenvolvido para fins acadêmicos - AT2 Média Geral

## � Informações Técnicas

- **Linguagem**: Kotlin
- **Framework UI**: Jetpack Compose
- **Design System**: Material 3
- **API Mínima**: Android 24 (Android 7.0 Nougat)
- **API Alvo**: Android 36
- **Licença**: Uso Acadêmico
