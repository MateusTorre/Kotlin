package com.example.dashfinanceiro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dashfinanceiro.ui.theme.DashFinanceiroTheme
import java.util.Locale
import kotlin.math.pow

// --- ENUM DE NAVEGAÇÃO ---
// Define quais telas existem no aplicativo. Funciona como um catálogo de destinos.

// --- ENUM DE NAVEGAÇÃO ---
// Uma Enumeração (Enum) funciona como uma lista fixa de opções.
// Aqui ela serve para dar um nome legível para cada tela do nosso aplicativo.
enum class TelaFinanceira {
    RESUMO,             // Representa a tela de menu principal
    JUROS_COMPOSTOS,    // Representa a tela da calculadora de juros
    CONVERSOR_MOEDA     // Representa a tela do conversor de moedas
}

// --- CLASSE PRINCIPAL (MAIN ACTIVITY) ---
// É a porta de entrada do aplicativo. Quando o app abre, o Android executa esta classe.
class MainActivity : ComponentActivity() {

    // Método obrigatório que o Android roda assim que o aplicativo inicia na memória
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // setContent avisa ao Android que a interface deste app será feita com Jetpack Compose
        setContent {

            // var: Cria uma variável comum que pode mudar de valor.
            // telaAtual: Nome que escolhemos para a variável que controla a tela ativa.
            // remember { ... }: Cria uma 'memória' para a tela. Sem isso, toda vez que o usuário
            // digita uma letra, a tela atual voltaria a ser o menu principal (RESUMO).
            // mutableStateOf(...): Faz o Android ficar vigiando essa variável. Se ela mudar de
            // RESUMO para JUROS_COMPOSTOS, o Android redesenha a tela na hora com a calculadora.
            // by: Atalho do Kotlin. Permite escrever 'telaAtual = ...' em vez de 'telaAtual.value = ...'
            var telaAtual by remember { mutableStateOf(TelaFinanceira.RESUMO) }

            // when: É o "escolha caso" do Kotlin. Ele olha o valor de 'telaAtual' e decide o que fazer.
            when (telaAtual) {

                // Se a variável 'telaAtual' for igual a RESUMO:
                TelaFinanceira.RESUMO ->
                    // Abre o menu principal e passa uma ação: quando a tela pedir para navegar,
                    // a variável 'telaAtual' recebe o novo destino escolhido pelo usuário.
                    TelaResumo(onNavegar = { destino -> telaAtual = destino })

                // Se a variável 'telaAtual' for igual a JUROS_COMPOSTOS:
                TelaFinanceira.JUROS_COMPOSTOS ->
                    // Abre a calculadora e passa uma ação: quando o usuário clicar em voltar,
                    // a variável 'telaAtual' é alterada de volta para a tela de RESUMO.
                    TelaJuros(onVoltar = { telaAtual = TelaFinanceira.RESUMO })

                // Se a variável 'telaAtual' for igual a CONVERSOR_MOEDA:
                TelaFinanceira.CONVERSOR_MOEDA ->
                    // Abre o conversor e passa uma ação: quando o usuário clicar em voltar,
                    // a variável 'telaAtual' é alterada de volta para a tela de RESUMO.
                    TelaConversor(onVoltar = { telaAtual = TelaFinanceira.RESUMO })
            }
        }
    }
}

// --- TELA DE MENU PRINCIPAL (RESUMO) ---
// @Composable: Avisa ao compilador do Android que esta função cria elementos visuais na tela.
// onNavegar: É um parâmetro especial (uma função) que permite a esta tela avisar à MainActivity
// que o usuário clicou em um botão e deseja mudar de tela.
@Composable
fun TelaResumo(onNavegar: (TelaFinanceira) -> Unit) {
    // Column: Coloca os componentes empilhados um embaixo do outro na vertical.
    Column(
        // modifier: Modifica as propriedades visuais da coluna.
        // Modifier.fillMaxSize(): Faz a coluna esticar e ocupar 100% da tela do celular.
        // padding(16.dp): Cria uma margem de segurança de 16dp para os elementos não colarem nas bordas físicas do celular.
        modifier = Modifier.fillMaxSize().padding(16.dp),
        // Alignment.CenterHorizontally: Centraliza todos os botões e textos de esquerda para a direita.
        horizontalAlignment = Alignment.CenterHorizontally,
        // Arrangement.Center: Centraliza o bloco inteiro de cima para baixo no meio exato da tela.
        verticalArrangement = Arrangement.Center
    ) {
        // Exibe o título principal do app com tamanho de letra grande (24sp)
        Text("Dashboard Financeiro", fontSize = 24.sp)

        // Coloca um espaço em branco invisível de 32dp de altura para afastar o título dos botões
        Spacer(modifier = Modifier.height(32.dp))

        // Cria um botão clicável.
        // onClick = { ... }: Código disparado quando o usuário pressiona o botão.
        // Aqui, ele ativa a função de navegação avisando que quer ir para a tela de JUROS_COMPOSTOS.
        Button(onClick = { onNavegar(TelaFinanceira.JUROS_COMPOSTOS) }) {
            // Texto escrito dentro do botão
            Text("Calculadora de Juros")
        }

        // Espaço em branco invisível de 16dp para afastar um botão do outro
        Spacer(modifier = Modifier.height(16.dp))

        // Cria o segundo botão da tela.
        // onClick: Ativa a função de navegação avisando que o destino agora é a tela CONVERSOR_MOEDA.
        Button(onClick = { onNavegar(TelaFinanceira.CONVERSOR_MOEDA) }) {
            // Texto escrito dentro do botão
            Text("Conversor de Moedas")
        }
    }
}

// --- DESAFIO 1: TELA DA CALCULADORA DE JUROS ---
// onVoltar: Parâmetro de função que serve para avisar o fechamento desta tela e retorno ao menu.
@Composable
fun TelaJuros(onVoltar: () -> Unit) {
    // ESTADOS DE INPUT: Guardam o que o usuário está digitando nas caixas de texto.
    // Inicialmente começam com um texto vazio ("").
    // O 'remember' garante que o texto digitado não suma quando a tela for atualizada.
    var capitalInput by remember { mutableStateOf("") } // Guarda o Capital Inicial digitado
    var taxaInput by remember { mutableStateOf("") }    // Guarda a Taxa de Juros digitada
    var tempoInput by remember { mutableStateOf("") }   // Guarda a quantidade de Meses digitada

    // ESTADO DE TEXTO DO RESULTADO: Guarda o texto com a resposta da conta matemática.
    // Começa vazio e só recebe texto quando o botão "Calcular" é acionado.
    var resultadoTexto by remember { mutableStateOf("") }

    // Cria a estrutura vertical da tela de juros
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
// Título estilizado da tela com tamanho de letra 22sp
        // Título estilizado da tela com tamanho de letra 22sp
        Text("Calculadora de Juros Compostos", fontSize = 22.sp)

        // Espaço de 24dp para separar o título da primeira caixa de entrada
        Spacer(modifier = Modifier.height(24.dp))

        // REQUISITO DE UI: Primeira caixa de texto para digitar o dinheiro (Capital Inicial)
        OutlinedTextField(
            value = capitalInput,
            onValueChange = { capitalInput = it },
            label = { Text("Capital Inicial (C)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        // Espaço de 12dp entre o campo do Capital e o campo da Taxa
        Spacer(modifier = Modifier.height(12.dp))

        // REQUISITO DE UI: Segunda caixa de texto para digitar a porcentagem (Taxa)
        OutlinedTextField(
            value = taxaInput,
            onValueChange = { taxaInput = it },
            label = { Text("Taxa de Juros Mensal (%)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        // Espaço de 12dp entre o campo da Taxa e o campo do Tempo
        Spacer(modifier = Modifier.height(12.dp))

        // REQUISITO DE UI: Terceira caixa de texto para digitar os meses (Tempo)
        OutlinedTextField(
            value = tempoInput,
            onValueChange = { tempoInput = it },
            label = { Text("Tempo (meses)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        // Espaço de 24dp para afastar os inputs do botão calcular
        Spacer(modifier = Modifier.height(24.dp))

        // REQUISITO DE UI: Botão Calcular
        Button(
            onClick = {
                // TRATAMENTO DE ERROS (CONVERSÃO SEGURA): Tenta ler o texto como número decimal, se falhar vira 0.0
                val c = capitalInput.toDoubleOrNull() ?: 0.0
                // REGRA DE NEGÓCIO DA TAXA: Converte 5% em formato decimal (0.05) para a fórmula
                val i = (taxaInput.toDoubleOrNull() ?: 0.0) / 100.0
                val t = tempoInput.toDoubleOrNull() ?: 0.0

                // REGRA DE NEGÓCIO: Formula matemática M = C * (1 + i)^t
                val montante = c * (1 + i).pow(t)
                val juros = montante - c

                // Salva o texto formatado no estado com duas casas decimais
                resultadoTexto = String.format(Locale.getDefault(), "Montante: R$ %.2f\nJuros Ganhos: R$ %.2f", montante, juros)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular")
        }

        // RENDERIZAÇÃO CONDICIONAL: Mostra o resultado apenas se a variável não estiver vazia
        if (resultadoTexto.isNotEmpty()) {
            Spacer(modifier = Modifier.height(24.dp))
            Text(resultadoTexto, fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(32.dp))

        // REQUISITO DE UI: Botão para retornar ao menu
        Button(onClick = onVoltar) {
            Text("Voltar")
        }
    }
}

// --- DESAFIO 2: TELA DO CONVERSOR DE MOEDAS ---
@Composable
fun TelaConversor(onVoltar: () -> Unit) {
    // ESTADO DE INPUT: Monitora o valor em Reais digitado
    var valorReaisInput by remember { mutableStateOf("") }

    // ESTADO DE TEXTO DO RESULTADO: Guarda a resposta com a cotação calculada
    var resultadoConversao by remember { mutableStateOf("") }

    // REGRAS DE NEGÓCIO: Valores fixos de taxas cambiais solicitados no desafio
    val taxaDolar = 5.00
    val taxaEuro = 5.50

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Conversor de Moedas", fontSize = 22.sp)
        Spacer(modifier = Modifier.height(24.dp))

        // REQUISITO DE UI: Campo de entrada de dados para o valor em Reais (R$)
        OutlinedTextField(
            value = valorReaisInput,
            onValueChange = { valorReaisInput = it },
            label = { Text("Valor em Reais (R$)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(24.dp))

        // REQUISITO DE UI: Botão que executa a conversão
        Button(
            onClick = {
                val reais = valorReaisInput.toDoubleOrNull() ?: 0.0

                // REGRA DE NEGÓCIO: Divisão do valor em Reais pela taxa de câmbio
                val valorEmDolar = reais / taxaDolar
                val valorEmEuro = reais / taxaEuro

                resultadoConversao = String.format(
                    Locale.getDefault(),
                    "Dólar (US$): $ %.2f\nEuro (€): € %.2f",
                    valorEmDolar,
                    valorEmEuro
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Converter")
        }

        // EXIBIÇÃO CONDICIONAL: Aparece apenas se houver resultado calculado
        if (resultadoConversao.isNotEmpty()) {
            Spacer(modifier = Modifier.height(24.dp))
            Text(resultadoConversao, fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(32.dp))

        // REQUISITO DE UI: Botão para retornar ao menu
        Button(onClick = onVoltar) {
            Text("Voltar")
        }
    }
}

// --- PREVISÃO DA INTERFACE (PREVIEW) ---
@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    DashFinanceiroTheme {
        TelaResumo(onNavegar = {})
    }
}
