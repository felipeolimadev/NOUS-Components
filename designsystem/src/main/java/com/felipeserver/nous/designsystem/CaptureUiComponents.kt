package com.felipeserver.nous.designsystem

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun NousPrimaryButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit,
) = NousPrimaryButton(onClick, modifier, enabled, NousGlassOverride(), content)

@Composable
fun NousPrimaryButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    glass: NousGlassOverride,
    content: @Composable RowScope.() -> Unit,
) {
    val shape = ButtonDefaults.shape
    val optical = if (enabled) nousGlassModifier(shape, glass) else null
    Button(
        onClick = onClick,
        modifier = modifier.then(optical ?: Modifier),
        enabled = enabled,
        shape = shape,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (optical == null) NousColors.Olive else Color.Transparent,
            contentColor = if (optical == null) MaterialTheme.colorScheme.onPrimary else NousColors.Ink,
        ),
        border = if (optical == null) null else BorderStroke(1.dp, NousColors.Border),
        content = content,
    )
}
