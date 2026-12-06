package com.felipeserver.nous.designsystem

import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

/**
 * Tipo mantido por compatibilidade. Configure a aparência com [NousGlassOverride].
 */
sealed interface NousToolbarOpticalEngine {
    /**
     * Implementação padrão baseada em Material 3 (sem efeitos ópticos de shader).
     * Serve como fallback quando nenhum engine óptico é fornecido.
     */
    object Fallback : NousToolbarOpticalEngine
}

/**
 * Valor mantido por compatibilidade com a assinatura original.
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
 * A barra reserva 48 dp de altura e 48 dp de largura por ação quando o espaço permite.
 * Ícones recomendados: 20–22 dp. A cápsula usa um raio de 22 dp.
 *
 * @param modifier Modificador encaminhado à raiz do componente.
 * @param enabled Quando falso, todas as ações ficam desabilitadas e o grupo recebe
 *   aparência de desabilitado (opacidade reduzida).
 * @param actions Lista de ações. Cada item define o conteúdo (ícone) e o callback
 *   independente. A ordem da lista define a ordem visual (LTR: esquerda → direita).
 * @param selectedIndex Índice da ação atualmente selecionada (opcional). Quando
 *   informado, aquela ação recebe destaque cromático de seleção.
 * @param contentDescription Descrição de acessibilidade para o grupo inteiro.
 * @param opticalEngine Argumento mantido por compatibilidade. Para desativar o vidro,
 *   use a sobrecarga com `glass = NousGlassOverride(enabled = false)`.
 */
@Composable
@Suppress("UNUSED_PARAMETER")
fun NousToolbarActionGroup(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    actions: List<NousToolbarAction>,
    selectedIndex: Int = -1,
    contentDescription: String? = null,
    opticalEngine: NousToolbarOpticalEngine = LocalNousToolbarOpticalEngine.current,
) = NousToolbarActionGroup(modifier, enabled, actions, selectedIndex, contentDescription, NousGlassOverride())

@Composable
fun NousToolbarActionGroup(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    actions: List<NousToolbarAction>,
    selectedIndex: Int = -1,
    contentDescription: String? = null,
    glass: NousGlassOverride,
) {
    val shape = RoundedCornerShape(22.dp)
    val optical = nousGlassModifier(shape, glass, enabledByDefault = true)

    Surface(
        modifier = modifier
            .then(optical ?: Modifier)
            .then(
                if (contentDescription == null) Modifier
                else Modifier.semantics { this.contentDescription = contentDescription },
            ),
        color = if (optical == null) NousColors.Surface else Color.Transparent,
        contentColor = NousColors.Ink,
        shape = shape,
        border = BorderStroke(1.dp, NousColors.Border),
        content = {
            Row(
                modifier = Modifier
                    .sizeIn(minHeight = 48.dp, minWidth = (48 * actions.size).dp),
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
            .sizeIn(minHeight = 48.dp, minWidth = 48.dp)
            .background(color = selectedColor, shape = RoundedCornerShape(22.dp))
            .nousFocusOutline(RoundedCornerShape(22.dp))
            .clickable(
                interactionSource = interactionSource,
                enabled = enabled,
                onClick = onClick,
            )
            .semantics {
                this.contentDescription = action.contentDescription ?: ""
            },
        contentAlignment = Alignment.Center,
    ) {
        action.content(
            Modifier
                .wrapContentHeight()
                .wrapContentWidth(),
            enabled,
        )
    }
}

@Composable
internal fun Modifier.nousFocusOutline(shape: Shape): Modifier {
    var focused by remember { mutableStateOf(false) }
    return onFocusChanged { focused = it.isFocused }
        .then(if (focused) Modifier.border(2.dp, NousColors.Olive, shape) else Modifier)
}
