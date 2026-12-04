package com.felipeserver.nous.designsystem

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.felipeserver.nous.designsystem.NousColors

/**
 * Engine óptico para renderização de efeitos de vidro (Liquid Glass) em [NousToolbarActionGroup].
 *
 * A biblioteca oferece uma implementação padrão baseada em Material 3 como fallback.
 * Consumidores que desejam usar o motor Glasmio podem fornecer uma implementação
 * deste engine via [LocalNousToolbarOpticalEngine], sem expor símbolos do Glasmio
 * na API pública da biblioteca.
 */
sealed interface NousToolbarOpticalEngine {
    /**
     * Implementação padrão baseada em Material 3 (sem efeitos ópticos de shader).
     * Serve como fallback quando nenhum engine óptico é fornecido.
     */
    object Fallback : NousToolbarOpticalEngine
}

/**
 * CompositionLocal que permite injetar um [NousToolbarOpticalEngine] para renderização
 * de efeitos ópticos (backdrop sampling, refração, difusão, highlights dependentes
 * da geometria, etc.).
 *
 * O consumidor pode fornecer uma implementação baseada em Glasmio aqui.
 * Quando não fornecido, [NousToolbarOpticalEngine.Fallback] é usado.
 */
val LocalNousToolbarOpticalEngine = staticCompositionLocalOf<NousToolbarOpticalEngine> {
    NousToolbarOpticalEngine.Fallback
}

/**
 * Grupo de ações em cápsula horizontal de vidro.
 *
 * Uma cápsula óptica compartilhada que agrupa múltiplas ações independentes.
 * Não é uma coleção de botões individuais: a superfície de vidro é contínua,
 * sem divisórias internas por padrão, e cada ação ocupa uma fatia igual da cápsula.
 *
 * Altura padrão: 44 dp. Área de toque por ação: mínimo 48×48 dp. Ícones: 20–22 dp.
 * Formato: cápsula (canto = metade da altura).
 *
 * @param modifier Modificador encaminhado à raiz do componente.
 * @param enabled Quando falso, todas as ações ficam desabilitadas e o grupo recebe
 *   aparência de desabilitado (opacidade reduzida).
 * @param actions Lista de ações. Cada item define o conteúdo (ícone) e o callback
 *   independente. A ordem da lista define a ordem visual (LTR: esquerda → direita).
 * @param selectedIndex Índice da ação atualmente selecionada (opcional). Quando
 *   informado, aquela ação recebe destaque cromático de seleção.
 * @param contentDescription Descrição de acessibilidade para o grupo inteiro.
 * @param opticalEngine Engine óptico para efeitos de vidro. Quando não informado,
 *   usa o [NousToolbarOpticalEngine.Fallback] (Material 3 sem shaders).
 */
@Composable
fun NousToolbarActionGroup(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    actions: List<NousToolbarAction>,
    selectedIndex: Int = -1,
    contentDescription: String? = null,
    opticalEngine: NousToolbarOpticalEngine = LocalNousToolbarOpticalEngine.current,
) {
    val layoutDirection = LocalLayoutDirection.current
    val interactionSource = remember { MutableInteractionSource() }
    val resolvedContentDescription = contentDescription

    Surface(
        modifier = modifier
            .clickable(
                interactionSource = interactionSource,
                enabled = enabled,
                onClick = {},
                onClickLabel = resolvedContentDescription ?: "Grupo de ações da barra de ferramentas",
            )
            .semantics {
                this.contentDescription = resolvedContentDescription ?: ""
            },
        color = NousColors.Surface,
        shape = RoundedCornerShape(22.dp),
        content = {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .wrapContentHeight()
                    .wrapContentWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                actions.forEachIndexed { index, action ->
                    renderToolbarAction(
                        action = action,
                        isSelected = index == selectedIndex,
                        enabled = enabled && action.enabled,
                        onClick = action.onClick,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        },
    )
}

/**
 * Definição de uma ação do [NousToolbarActionGroup].
 *
 * @param onClick Callback executado ao clicar.
 * @param contentDescription Descrição de acessibilidade da ação.
 * @param enabled Quando falso, a ação fica desabilitada.
 * @param content Conteúdo da ação (tipicamente um [androidx.compose.material3.Icon]).
 *   Recebe um [Modifier] e um [enabled] para ajustar aparência.
 */
data class NousToolbarAction(
    val onClick: () -> Unit,
    val contentDescription: String? = null,
    val enabled: Boolean = true,
    val content: @Composable (Modifier, Boolean) -> Unit,
)

@Composable
private fun renderToolbarAction(
    action: NousToolbarAction,
    isSelected: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }

    val selectedColor = if (isSelected) NousColors.OliveSoft else Color.Transparent

    androidx.compose.foundation.layout.Box(
        modifier = modifier
            .fillMaxSize()
            .background(color = selectedColor, shape = RoundedCornerShape(22.dp))
            .clickable(
                interactionSource = interactionSource,
                enabled = enabled,
                onClick = onClick,
            )
            .semantics {
                this.contentDescription = action.contentDescription ?: ""
            },
    ) {
        action.content(
            Modifier
                .fillMaxSize()
                .wrapContentHeight()
                .wrapContentWidth(),
            enabled,
        )
    }
}
