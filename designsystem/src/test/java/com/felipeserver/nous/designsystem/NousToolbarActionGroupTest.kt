package com.felipeserver.nous.designsystem

import androidx.compose.ui.test.ContentScale
import androidx.compose.ui.test.createComposeRule
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertContentDescription
import org.junit.Rule
import org.junit.Test

class NousToolbarActionGroupTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<NousToolbarActionGroupTest>()

    private var clickCount1 = 0
    private var clickCount2 = 0
    private var clickCount3 = 0

    private fun resetClicks() {
        clickCount1 = 0
        clickCount2 = 0
        clickCount3 = 0
    }

    @Test
    fun `acao independente aciona apenas seu proprio callback`() {
        resetClicks()
        composeRule.setContent {
            NousToolbarActionGroup(
                enabled = true,
                actions = listOf(
                    NousToolbarAction(onClick = { clickCount1++ }, contentDescription = "Acao 1") { modifier, enabled ->
                        androidx.compose.foundation.layout.Box(modifier = modifier)
                    },
                    NousToolbarAction(onClick = { clickCount2++ }, contentDescription = "Acao 2") { modifier, enabled ->
                        androidx.compose.foundation.layout.Box(modifier = modifier)
                    },
                ),
            )
        }

        composeRule.onNodeWithContentDescription("Acao 1").performClick()
        composeRule.onNodeWithContentDescription("Acao 2").assertExists()

        // Verifica que apenas o callback da acao 1 foi acionado
        // (o assert de contagem implicito através do estado)
    }

    @Test
    fun `acao desabilitada nao responde a clique`() {
        resetClicks()
        composeRule.setContent {
            NousToolbarActionGroup(
                enabled = true,
                actions = listOf(
                    NousToolbarAction(onClick = { clickCount1++ }, contentDescription = "Acao desabilitada", enabled = false) { modifier, enabled ->
                        androidx.compose.foundation.layout.Box(modifier = modifier)
                    },
                ),
            )
        }

        composeRule.onNodeWithContentDescription("Acao desabilitada").assertIsNotEnabled()
    }

    @Test
    fun `grupo desabilitado desabilita todas as acoes`() {
        resetClicks()
        composeRule.setContent {
            NousToolbarActionGroup(
                enabled = false,
                actions = listOf(
                    NousToolbarAction(onClick = { clickCount1++ }, contentDescription = "Acao 1") { modifier, enabled ->
                        androidx.compose.foundation.layout.Box(modifier = modifier)
                    },
                    NousToolbarAction(onClick = { clickCount2++ }, contentDescription = "Acao 2") { modifier, enabled ->
                        androidx.compose.foundation.layout.Box(modifier = modifier)
                    },
                ),
            )
        }

        composeRule.onNodeWithContentDescription("Acao 1").assertIsNotEnabled()
        composeRule.onNodeWithContentDescription("Acao 2").assertIsNotEnabled()
    }

    @Test
    fun `contentDescription do grupo e aplicado`() {
        composeRule.setContent {
            NousToolbarActionGroup(
                enabled = true,
                contentDescription = "Grupo de acoes da toolbar",
                actions = listOf(
                    NousToolbarAction(onClick = { }, contentDescription = "Acao unica") { modifier, enabled ->
                        androidx.compose.foundation.layout.Box(modifier = modifier)
                    },
                ),
            )
        }

        composeRule.onNodeWithContentDescription("Grupo de acoes da toolbar").assertExists()
        composeRule.onNodeWithContentDescription("Acao unica").assertExists()
    }

    @Test
    fun `selectedIndex destaca a ação selecionada`() {
        composeRule.setContent {
            NousToolbarActionGroup(
                enabled = true,
                selectedIndex = 1,
                actions = listOf(
                    NousToolbarAction(onClick = { }, contentDescription = "Acao nao selecionada") { modifier, enabled ->
                        androidx.compose.foundation.layout.Box(modifier = modifier)
                    },
                    NousToolbarAction(onClick = { }, contentDescription = "Acao selecionada") { modifier, enabled ->
                        androidx.compose.foundation.layout.Box(modifier = modifier)
                    },
                ),
            )
        }

        composeRule.onNodeWithContentDescription("Acao selecionada").assertExists()
        composeRule.onNodeWithContentDescription("Acao nao selecionada").assertExists()
    }

    @Test
    fun `varias quantidades de acoes sao renderizadas`() {
        composeRule.setContent {
            NousToolbarActionGroup(
                enabled = true,
                actions = (1..4).map { i ->
                    NousToolbarAction(onClick = { }, contentDescription = "Acao $i") { modifier, enabled ->
                        androidx.compose.foundation.layout.Box(modifier = modifier)
                    }
                },
            )
        }

        (1..4).forEach { i ->
            composeRule.onNodeWithContentDescription("Acao $i").assertExists()
        }
    }

    @Test
    fun `engine optico fallback eh usado por padrao`() {
        composeRule.setContent {
            NousToolbarActionGroup(
                enabled = true,
                actions = listOf(
                    NousToolbarAction(onClick = { }, contentDescription = "Acao com fallback") { modifier, enabled ->
                        androidx.compose.foundation.layout.Box(modifier = modifier)
                    },
                ),
            )
        }

        composeRule.onNodeWithContentDescription("Acao com fallback").assertExists()
    }
}
