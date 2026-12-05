package com.felipeserver.nous.designsystem

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class NousGlassStyleTest {
    private val defaults = NousGlassStyle()

    @Test
    fun defaultValuesFollowEachComponentRole() {
        assertEquals(
            NousGlassValues(.92f, .50f, .15f),
            defaults.resolve(NousGlassOverride(), enabledByDefault = true, menu = false),
        )
        assertEquals(
            NousGlassValues(.96f, .50f, 0f),
            defaults.resolve(NousGlassOverride(), enabledByDefault = true, menu = true),
        )
        assertNull(defaults.resolve(NousGlassOverride(), enabledByDefault = false, menu = false))
    }

    @Test
    fun instanceValuesOnlyReplaceSpecifiedThemeValues() {
        val theme = NousGlassStyle(diffusion = .7f, menuOpacity = .98f)
        assertEquals(
            NousGlassValues(.98f, .7f, .25f),
            theme.resolve(NousGlassOverride(refraction = .25f), enabledByDefault = true, menu = true),
        )
        assertEquals(
            NousGlassValues(.92f, .7f, 0f),
            theme.resolve(NousGlassOverride(enabled = true, refraction = 0f), enabledByDefault = false, menu = false),
        )
        assertNull(theme.resolve(NousGlassOverride(enabled = false, opacity = 1f), enabledByDefault = true, menu = true))
    }

    @Test(expected = IllegalArgumentException::class)
    fun settingsRejectNonFiniteValues() {
        NousGlassOverride(diffusion = Float.NaN)
    }
}
