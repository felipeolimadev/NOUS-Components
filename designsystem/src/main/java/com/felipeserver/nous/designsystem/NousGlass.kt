package com.felipeserver.nous.designsystem

import android.os.Build
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.unit.dp
import io.github.neoruaa.glasmio.glass.GlasmioBackdropHost
import io.github.neoruaa.glasmio.glass.rememberCrossWindowBackdrop
import io.github.neoruaa.glasmio.glass.render.Backdrop
import io.github.neoruaa.glasmio.glass.render.drawBackdrop
import io.github.neoruaa.glasmio.glass.render.effects.blur
import io.github.neoruaa.glasmio.glass.render.effects.lens

/** Theme settings for the frosted glass. All values range from zero to one. */
@Immutable
data class NousGlassStyle(
    val opacity: Float = 0.92f,
    val diffusion: Float = 0.50f,
    val refraction: Float = 0.15f,
    val menuOpacity: Float = 0.96f,
    val menuRefraction: Float = 0f,
) {
    init {
        require(listOf(opacity, diffusion, refraction, menuOpacity, menuRefraction).all { it in 0f..1f })
    }
}

/** Null fields inherit the component's defaults. Set [enabled] to override its glass policy. */
@Immutable
data class NousGlassOverride(
    val enabled: Boolean? = null,
    val opacity: Float? = null,
    val diffusion: Float? = null,
    val refraction: Float? = null,
) {
    init {
        require(listOfNotNull(opacity, diffusion, refraction).all { it in 0f..1f })
    }
}

internal val LocalNousGlassStyle = compositionLocalOf { NousGlassStyle() }
private val LocalNousBackdrop = staticCompositionLocalOf<Backdrop?> { null }

/** Draw [background] under [content]. Place glass controls and their popup anchors in [content]. */
@Composable
fun NousGlassHost(
    modifier: Modifier = Modifier,
    background: @Composable BoxScope.() -> Unit,
    content: @Composable BoxScope.() -> Unit,
) {
    if (supportsNousGlass() && !LocalReduceTransparency.current) {
        GlasmioBackdropHost(
            modifier = modifier,
            sampledContent = { background() },
            overlayContent = { backdrop ->
                CompositionLocalProvider(LocalNousBackdrop provides backdrop) { content() }
            },
        )
    } else {
        Box(modifier) {
            background()
            CompositionLocalProvider(LocalNousBackdrop provides null) { content() }
        }
    }
}

@Composable
private fun supportsNousGlass() =
    !LocalInspectionMode.current && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU

internal data class NousGlassValues(val opacity: Float, val diffusion: Float, val refraction: Float)

internal fun NousGlassStyle.resolve(
    override: NousGlassOverride,
    enabledByDefault: Boolean,
    menu: Boolean,
): NousGlassValues? {
    if (!(override.enabled ?: enabledByDefault)) return null
    return NousGlassValues(
        opacity = override.opacity ?: if (menu) menuOpacity else opacity,
        diffusion = override.diffusion ?: diffusion,
        refraction = override.refraction ?: if (menu) menuRefraction else refraction,
    )
}

/** Returns null when the component must draw its ordinary opaque surface. */
@Composable
internal fun nousGlassModifier(
    shape: Shape,
    glass: NousGlassOverride,
    enabledByDefault: Boolean = false,
    menu: Boolean = false,
): Modifier? {
    if (LocalReduceTransparency.current || !supportsNousGlass()) return null
    val source = LocalNousBackdrop.current ?: return null
    val settings = LocalNousGlassStyle.current.resolve(glass, enabledByDefault, menu) ?: return null
    val backdrop = if (menu) rememberCrossWindowBackdrop(source) else source
    val veil = NousColors.GlassVeil.copy(alpha = settings.opacity)
    return Modifier.drawBackdrop(
        backdrop = backdrop,
        shape = { shape },
        effects = {
            if (settings.diffusion > 0f) blur((settings.diffusion * 48).dp.toPx())
            if (settings.refraction > 0f) {
                lens(refractionHeight = 12.dp.toPx(), refractionAmount = (settings.refraction * 20).dp.toPx())
            }
        },
        highlight = null,
        shadow = null,
        onDrawSurface = { drawRect(veil) },
    )
}
