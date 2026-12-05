package com.felipeserver.nous.designsystem

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
val LocalReduceTransparency = staticCompositionLocalOf { false }

@Composable
fun NousDropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    content: @Composable ColumnScope.() -> Unit,
) = NousDropdownMenu(expanded, onDismissRequest, NousGlassOverride(), content)

@Composable
fun NousDropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    glass: NousGlassOverride,
    content: @Composable ColumnScope.() -> Unit,
) {
    val shape = RoundedCornerShape(16.dp)
    val optical = nousGlassModifier(shape, glass, enabledByDefault = true, menu = true)
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        modifier = optical ?: Modifier,
        containerColor = if (optical == null) NousColors.Muted else Color.Transparent,
        tonalElevation = 0.dp,
        shape = shape,
        shadowElevation = 6.dp,
        border = BorderStroke(1.dp, NousColors.Border),
        content = {
            CompositionLocalProvider(LocalContentColor provides NousColors.Ink) { content() }
        },
    )
}

@Composable
fun NousOptionSurface(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
    content: @Composable () -> Unit,
) = NousOptionSurface(selected, onClick, modifier, compact, NousGlassOverride(), content)

@Composable
fun NousOptionSurface(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
    glass: NousGlassOverride,
    content: @Composable () -> Unit,
) {
    val shape = RoundedCornerShape(if (compact) 10.dp else 12.dp)
    val optical = nousGlassModifier(shape, glass)
    Surface(
        onClick = onClick,
        modifier = modifier.then(optical ?: Modifier).semantics { this.selected = selected },
        shape = shape,
        color = if (optical != null) Color.Transparent else if (selected) NousColors.OliveSoft else NousColors.Canvas,
        contentColor = NousColors.Ink,
        border = BorderStroke(
            if (selected && !compact) 1.25.dp else 1.dp,
            if (selected) NousColors.Olive else NousColors.Border,
        ),
        content = content,
    )
}

@Composable
fun NousCard(content: @Composable () -> Unit) = NousCard(NousGlassOverride(), content)

@Composable
fun NousCard(glass: NousGlassOverride, content: @Composable () -> Unit) {
    val shape = RoundedCornerShape(18.dp)
    val optical = nousGlassModifier(shape, glass)
    Surface(
        modifier = Modifier.fillMaxWidth().then(optical ?: Modifier),
        color = if (optical == null) NousColors.Surface else Color.Transparent,
        contentColor = NousColors.Ink,
        shape = shape,
        border = BorderStroke(1.dp, NousColors.Border),
        content = content,
    )
}
