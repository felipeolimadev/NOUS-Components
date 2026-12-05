package com.felipeserver.nous.sample

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.felipeserver.nous.designsystem.*

internal enum class GalleryMenu { Closed, Article, Sort }

@Composable
internal fun GlassGallery(
    initialDark: Boolean = false,
    initialReduced: Boolean = false,
    initialMenu: GalleryMenu = GalleryMenu.Closed,
) {
    var dark by rememberSaveable { mutableStateOf(initialDark) }
    var reduced by rememberSaveable { mutableStateOf(initialReduced) }
    var activeMenu by rememberSaveable { mutableStateOf(initialMenu) }
    var order by rememberSaveable { mutableIntStateOf(0) }
    var selectedAction by rememberSaveable { mutableIntStateOf(0) }
    val sortLabels = listOf("Mais recentes", "Mais antigos", "Título A–Z")
    NousTheme(darkTheme = dark, glass = NousGlassStyle()) {
        CompositionLocalProvider(LocalReduceTransparency provides reduced) {
            NousGlassHost(
                modifier = Modifier.fillMaxSize().systemBarsPadding(),
                background = {
                    Column(
                        Modifier.fillMaxSize().background(NousColors.Canvas)
                            .verticalScroll(rememberScrollState()).padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        Spacer(Modifier.height(55.dp))
                        Text("Caderno de leitura", style = MaterialTheme.typography.labelLarge, color = NousColors.Olive)
                        Text("Como as cidades se reinventam à noite", style = MaterialTheme.typography.headlineLarge, color = NousColors.Ink)
                        Text("12 min de leitura · Ensaio", color = NousColors.Secondary)
                        Spacer(Modifier.height(24.dp))
                        NousCard {
                            Row(
                                Modifier.padding(16.dp),
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text("Arquitetura e memória", Modifier.weight(1f), color = NousColors.Ink)
                                Canvas(Modifier.size(96.dp)) {
                                    drawRect(Color(0xFFEFBC67))
                                    drawCircle(Color(0xFF386669), size.minDimension * .40f, Offset(size.width * .55f, size.height * .38f))
                                    drawLine(Color(0xFF59394F), Offset(0f, size.height), Offset(size.width, 0f), size.width * .18f)
                                }
                            }
                        }
                        NousCard {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("Tema escuro", Modifier.weight(1f))
                                    Switch(dark, { dark = it })
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("Reduzir transparência", Modifier.weight(1f))
                                    Switch(reduced, { reduced = it })
                                }
                                NousOptionSurface(
                                    selected = selectedAction == 1,
                                    onClick = { selectedAction = 1 },
                                ) { Text("Modo de leitura", Modifier.padding(12.dp)) }
                                NousPrimaryButton(onClick = { selectedAction = 0 }) { Text("Concluir") }
                            }
                        }
                        Spacer(Modifier.height(72.dp))
                    }
                },
                content = {
                    Box(Modifier.align(Alignment.TopEnd).padding(top = 252.dp, end = 24.dp)) {
                        OutlinedButton(
                            onClick = { activeMenu = GalleryMenu.Sort },
                            border = BorderStroke(1.dp, NousColors.Border),
                        ) { Text("Ordenar") }
                        NousDropdownMenu(
                            expanded = activeMenu == GalleryMenu.Sort,
                            onDismissRequest = { activeMenu = GalleryMenu.Closed },
                            glass = NousGlassOverride(diffusion = .65f),
                        ) {
                            sortLabels.forEachIndexed { index, label ->
                                GalleryMenuItem(label, index == order) {
                                    order = index
                                    activeMenu = GalleryMenu.Closed
                                }
                            }
                        }
                    }
                    Box(Modifier.align(Alignment.TopEnd).padding(top = 16.dp, end = 24.dp)) {
                        OutlinedIconButton(
                            onClick = { activeMenu = GalleryMenu.Article },
                            modifier = Modifier.semantics { contentDescription = "Mais ações" },
                            border = BorderStroke(1.dp, NousColors.Border),
                            colors = IconButtonDefaults.outlinedIconButtonColors(contentColor = NousColors.Ink),
                        ) { Text("⋯", style = MaterialTheme.typography.titleLarge) }
                        NousDropdownMenu(activeMenu == GalleryMenu.Article, { activeMenu = GalleryMenu.Closed }) {
                            listOf("Abrir no navegador", "Compartilhar link", "Arquivar artigo").forEach {
                                GalleryMenuItem(it) { activeMenu = GalleryMenu.Closed }
                            }
                            HorizontalDivider(color = NousColors.Border)
                            Text("LEITURA", Modifier.padding(16.dp), color = NousColors.Secondary)
                            GalleryMenuItem("Modo de leitura", selectedAction == 1) {
                                selectedAction = 1
                                activeMenu = GalleryMenu.Closed
                            }
                            GalleryMenuItem("Exibição padrão", selectedAction == 0) {
                                selectedAction = 0
                                activeMenu = GalleryMenu.Closed
                            }
                            GalleryMenuItem("Adicionar aos favoritos") { activeMenu = GalleryMenu.Closed }
                        }
                    }
                    NousToolbarActionGroup(
                        modifier = Modifier.align(Alignment.BottomCenter).padding(16.dp).widthIn(max = 280.dp).fillMaxWidth(),
                        selectedIndex = selectedAction,
                        actions = listOf("Biblioteca", "Leitura").mapIndexed { index, label ->
                            NousToolbarAction(
                                onClick = { selectedAction = index },
                                contentDescription = label,
                            ) { modifier, _ ->
                                Text(
                                    label,
                                    modifier.padding(horizontal = 6.dp),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = NousColors.Ink,
                                )
                            }
                        },
                    )
                },
            )
        }
    }
}

private fun Modifier.menuSelection(selected: Boolean, selection: Color): Modifier =
    if (selected) background(selection).semantics { this.selected = true } else this

@Composable
private fun GalleryMenuItem(label: String, selected: Boolean = false, onClick: () -> Unit) {
    DropdownMenuItem(
        text = { Text(label) },
        onClick = onClick,
        modifier = Modifier.menuSelection(selected, NousColors.OliveSoft),
        leadingIcon = if (selected) { { Text("✓", color = NousColors.Olive) } } else null,
    )
}

@Preview(widthDp = 400, heightDp = 820)
@Composable
private fun GlassArticleMenuDarkPreview() = GlassGallery(initialDark = true, initialMenu = GalleryMenu.Article)

@Preview(widthDp = 400, heightDp = 820, fontScale = 1.5f)
@Composable
private fun GlassSortMenuLightPreview() = GlassGallery(initialReduced = true, initialMenu = GalleryMenu.Sort)

@Preview(widthDp = 400, heightDp = 820)
@Composable
private fun GlassToolbarLightPreview() = GlassGallery()
