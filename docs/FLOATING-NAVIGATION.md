> **Registro histórico da biblioteca legada.** Não executar como plano de migração vigente; consulte o AGENTS.md e o Design System oficial.

# Barra de navegação flutuante

```kotlin
val LocalNousReduceMotion: ProvidableCompositionLocal<Boolean>

data class NousNavigationItem(
    val id: String,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector = icon,
)

data class NousNavigationSearchLabels(
    val search: String,
    val placeholder: String = search,
    val close: String,
    val clear: String,
    val backToTabs: String,
)

@Composable
fun NousFloatingNavigationBar(
    items: List<NousNavigationItem>,
    selectedId: String?,
    compact: Boolean,
    query: String,
    searchExpanded: Boolean,
    searchLabels: NousNavigationSearchLabels,
    onSelect: (String) -> Unit,
    onQueryChange: (String) -> Unit,
    onSearchOpen: () -> Unit,
    onSearchClose: () -> Unit,
    onSearchCollapseToTabs: () -> Unit,
    modifier: Modifier = Modifier,
    bottomInset: Dp = 0.dp,
    onSearchSubmit: (String) -> Unit = {},
    glass: NousGlassOverride = NousGlassOverride(),
)
```

Use identificadores únicos e estáveis. O estado de pesquisa prevalece sobre o estado compacto. A aba ativa usa seu ícone selecionado, o token `Olive` e semântica de aba selecionada. Rótulos permanecem disponíveis para leitores de tela no estado compacto. A biblioteca solicita foco e teclado quando a busca abre e restaura o foco do acionador quando ela fecha. O consumidor pode distinguir voltar às abas de fechar a busca e decidir quando apagar a consulta.

Passe em `bottomInset` apenas a área inferior ainda não aplicada, sem o IME. A barra considera o maior valor entre essa área, o teclado e a margem mínima. Em uma Activity edge-to-edge, use `adjustResize` e deixe a barra aplicar o inset do IME. O app define o comportamento do botão Voltar após o teclado ser fechado. `LocalNousReduceMotion` tem padrão `false` e complementa a escala de animação do sistema. `LocalReduceTransparency` força as alternativas opacas.

## Exemplo com as duas barras

```kotlin
NousGlassHost(
    modifier = Modifier.fillMaxSize(),
    background = {
        LazyColumn(contentPadding = PaddingValues(top = 80.dp, bottom = 96.dp + safeBottom)) {
            items(titles) { Text(it) }
        }
    },
    content = {
        NousToolbarActionGroup(
            modifier = Modifier.align(Alignment.TopEnd).statusBarsPadding().width(104.dp),
            actions = topActions,
        )
        NousFloatingNavigationBar(
            modifier = Modifier.align(Alignment.BottomCenter),
            items = tabs,
            selectedId = selectedId,
            compact = compact,
            query = query,
            searchExpanded = searching,
            searchLabels = searchLabels,
            bottomInset = safeBottom,
            onSelect = { selectedId = it },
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
```

Instale `NousTheme` acima do host. A lista em `background` fornece os pixels para amostragem. Coloque as duas barras em `content`. A barra superior já fornece forma de cápsula, borda tonal, superfície de vidro ou opaca e contorno de foco por ação. O app fornece somente o posicionamento, a largura e o conteúdo das ações. Sem o host ou suporte ao efeito, a superfície usa os mesmos tokens opacos do tema.

Veja [o fixture compilável do sample](../sample/src/main/java/com/felipeserver/nous/sample/FloatingNavigationExample.kt). Os previews mostram expandido, compacto e busca no escuro com fonte a 150% e redução de transparência.
