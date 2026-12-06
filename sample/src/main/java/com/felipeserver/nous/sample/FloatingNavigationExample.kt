package com.felipeserver.nous.sample

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.felipeserver.nous.designsystem.*

@Composable
internal fun FloatingNavigationExample(
    startSearching: Boolean = false,
    darkTheme: Boolean = false,
    reduced: Boolean = false,
    startCompact: Boolean = false,
    onShowGlassGallery: (() -> Unit)? = null,
) {
    var selected by rememberSaveable { mutableStateOf("library") }
    var searching by rememberSaveable { mutableStateOf(startSearching) }
    var query by rememberSaveable { mutableStateOf(if (startSearching) "Leitura" else "") }
    var dark by rememberSaveable { mutableStateOf(darkTheme) }
    val list = rememberLazyListState(initialFirstVisibleItemIndex = if (startCompact) 1 else 0)
    val compact by remember { derivedStateOf { list.firstVisibleItemIndex > 0 } }
    val bottomInset = with(LocalDensity.current) { WindowInsets.navigationBars.getBottom(this).toDp() }
    val visibleTitles = demoTitles.map { if (selected == "archive") "Arquivo · $it" else it }
        .filter { !searching || it.contains(query, ignoreCase = true) }
    NousTheme(darkTheme = dark) {
        CompositionLocalProvider(
            LocalReduceTransparency provides reduced,
            LocalNousReduceMotion provides reduced,
        ) {
            NousGlassHost(
                modifier = Modifier.fillMaxSize().background(NousColors.Canvas),
                background = {
                    LazyColumn(
                        state = list,
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 104.dp, bottom = 96.dp + bottomInset),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        item {
                            Text(
                                if (selected == "archive") "Arquivo" else "Biblioteca",
                                style = MaterialTheme.typography.headlineLarge,
                                color = NousColors.Ink,
                            )
                        }
                        items(visibleTitles.size) { index ->
                            NousCard {
                                Column(Modifier.padding(20.dp)) {
                                    Text(visibleTitles[index], style = MaterialTheme.typography.titleLarge)
                                    Text("Caderno editorial", color = NousColors.Secondary)
                                }
                            }
                        }
                    }
                },
                content = {
                    NousToolbarActionGroup(
                        modifier = Modifier.align(Alignment.TopEnd).statusBarsPadding()
                            .padding(top = 10.dp, end = 20.dp).width(104.dp),
                        contentDescription = "Ações da biblioteca",
                        actions = listOf(
                            NousToolbarAction(onClick = { dark = !dark }, contentDescription = "Alternar tema") { iconModifier, _ ->
                                Icon(themeIcon, null, iconModifier.size(22.dp))
                            },
                            NousToolbarAction(
                                onClick = onShowGlassGallery ?: { searching = !searching },
                                contentDescription = if (onShowGlassGallery == null) "Alternar busca" else "Abrir exemplos de vidro",
                            ) { iconModifier, _ ->
                                Icon(destinations.first().icon, null, iconModifier.size(22.dp))
                            },
                        ),
                    )
                    NousFloatingNavigationBar(
                        modifier = Modifier.align(Alignment.BottomCenter),
                        items = destinations,
                        selectedId = selected,
                        compact = compact,
                        query = query,
                        searchExpanded = searching,
                        searchLabels = NousNavigationSearchLabels(
                            search = "Buscar artigos",
                            placeholder = "Título, autor ou site",
                            close = "Fechar busca",
                            clear = "Limpar busca",
                            backToTabs = "Voltar para abas",
                        ),
                        bottomInset = bottomInset,
                        onSelect = { selected = it },
                        onQueryChange = { query = it },
                        onSearchOpen = { searching = true },
                        onSearchClose = {
                            searching = false
                            query = ""
                        },
                        onSearchCollapseToTabs = { searching = false },
                    )
                },
            )
        }
    }
}

private fun sampleIcon(name: String, path: String) = ImageVector.Builder(name, 24.dp, 24.dp, 24f, 24f)
    .addPath(PathParser().parsePathString(path).toNodes(), fill = SolidColor(Color.Black))
    .build()

private val destinations = listOf(
    NousNavigationItem(
        "library", "Biblioteca",
        sampleIcon("Book outline", "M3 4H10L12 6L14 4H21V19H14L12 21L10 19H3ZM5 6V17H11V8L9 6ZM13 8V17H19V6H15Z"),
        sampleIcon("Book filled", "M3 4H9L11 6V20L9 18H3ZM13 6L15 4H21V18H15L13 20Z"),
    ),
    NousNavigationItem(
        "archive", "Arquivo",
        sampleIcon("Archive outline", "M3 4H21V9H20V20H4V9H3ZM5 6V7H19V6ZM6 9V18H18V9ZM9 11H15V13H9Z"),
        sampleIcon("Archive filled", "M3 4H21V8H3ZM4 9H20V20H4ZM9 11V13H15V11Z"),
    ),
)
private val themeIcon = sampleIcon("Theme", "M12 3A9 9 0 1 0 12 21A9 9 0 1 0 12 3ZM12 5A7 7 0 1 1 12 19Z")
private val demoTitles = List(16) { "Leitura " + (it + 1) + " · Ideias para guardar" }

@Preview(widthDp = 390, heightDp = 760)
@Composable
private fun FloatingNavigationSelectedPreview() = FloatingNavigationExample()

@Preview(widthDp = 390, heightDp = 760)
@Composable
private fun FloatingNavigationCompactPreview() = FloatingNavigationExample(startCompact = true)

@Preview(widthDp = 360, heightDp = 760, fontScale = 1.5f)
@Composable
private fun FloatingNavigationSearchPreview() = FloatingNavigationExample(
    startSearching = true, darkTheme = true, reduced = true,
)
