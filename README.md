> **LEGADO — referência histórica.** Para novas integrações, use exclusivamente [NOUS Design System main](https://github.com/felipeolimadev/Design-System-NOUS/tree/main). Os exemplos abaixo preservam o histórico, não constituem instruções atuais.

# NOUS Components

Biblioteca independente de componentes Jetpack Compose extraída fielmente do `designsystem` do NOUSReadItLater no SHA `be60a63c02a41c203dfbe71cbfd32c662353320f` (branch `liquid-glass`).

O destino é a fonte de manutenção da biblioteca extraída, com código, documentação e exemplo para adoção por outros projetos Android Compose.

## Módulos

| Módulo | Responsabilidade |
|--------|------------------|
| `:designsystem` | API pública `com.felipeserver.nous.designsystem` — tema, cores, barras flutuantes e componentes de conteúdo, com vidro configurável por `NousGlassHost`. |
| `:sample` | App independente que usa **somente a API pública**. Demonstra as barras sobre conteúdo rolável e os exemplos de vidro dos demais componentes. |

## Componentes públicos

O pacote público é `com.felipeserver.nous.designsystem`. Todas as famílias abaixo permanecem sob o mesmo namespace e pacote.

### Barra de navegação flutuante

`NousFloatingNavigationBar` desenha as abas, o botão de busca e o campo expandido. A aba ativa usa o ícone selecionado e o token `Olive` sobre fundo transparente. O app fornece destinos e controla a compactação, a seleção e a busca. Confira as [assinaturas públicas e o exemplo com as duas barras no mesmo NousGlassHost](docs/FLOATING-NAVIGATION.md).

### 1. NousTheme

Instala `MaterialTheme`, `NousColors` e a tipografia editorial. Deve envolver todo consumo da biblioteca.

```kotlin
@Composable
fun NousTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
)
```

- `darkTheme` padrão segue o sistema.
- Mapeamento Material 3: `primary = Olive`, `onPrimary = Surface` (claro) / `#252922` (escuro), `secondary = Clay`, `background = Canvas`, `onBackground = Ink`, `surface = Surface`, `onSurface = Ink`, `surfaceVariant = Muted`, `onSurfaceVariant = Secondary`, `outline = Border`.
- Tipografia com títulos editoriais em serifa (`displaySmall`, `headlineLarge`, `headlineMedium`) e controles em tipografia do sistema.

### 2. NousColors

Objeto público com getters `@Composable` para a paleta ativa (clara ou escura), fornecida via `CompositionLocal` (`LocalReaderPalette`) com fallback claro.

Tokens: `Canvas`, `Surface`, `Muted`, `Ink`, `Secondary`, `Tertiary`, `Olive`, `OliveSoft`, `Clay`, `Border`, `Offline`, `OfflineSoft`, `GlassVeil`, `GlassVeilDense`, `GlassHighlightTop`, `GlassHighlightBottom`, `GlassInnerTop`, `GlassShadow`, `GlassScrim`, `GlassAccent`.

### 3. LocalReduceTransparency

`CompositionLocal<Boolean>` separado, default `false`, fornecido separadamente pelo consumidor com `CompositionLocalProvider`. Quando verdadeiro, o menu usa o fundo opaco (`GlassVeilDense`) em vez do translúcido padrão (`GlassVeil`).

```kotlin
val LocalReduceTransparency = staticCompositionLocalOf { false }
```

A preferência, persistência e configuração permanecem no consumidor.

### 4. NousDropdownMenu

Wrapper da primitiva Material 3 `DropdownMenu`. O consumidor controla `expanded` e `onDismissRequest`; o slot `ColumnScope` é entregue ao Material.

```kotlin
@Composable
fun NousDropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    content: @Composable ColumnScope.() -> Unit,
)
```

- Cantos de 16 dp, borda de 1 dp, sombra de 6 dp.
- Borda usa `GlassHighlightTop.copy(alpha = 0.72f)`.
- Fundo padrão: `GlassVeil.copy(alpha = 0.92f)`. Com redução de transparência: `GlassVeilDense.copy(alpha = 1f)`.
- Coloque o acionador e o menu no mesmo contêiner de ancoragem. Rótulos, acessibilidade, seleção e ordem de callbacks pertencem ao consumidor.

### 5. NousOptionSurface

Wrapper de `Surface` clicável. Acrescenta semântica `selected` ao `modifier` recebido.

```kotlin
@Composable
fun NousOptionSurface(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
    content: @Composable () -> Unit,
)
```

- Variante padrão: cantos de 12 dp. Compacta: cantos de 10 dp.
- Borda de 1,25 dp **somente** quando selecionada e padrão (não compacta). Todos os outros cruzamentos têm borda de 1 dp.
- Selecionada: fundo `OliveSoft`, borda `Olive`. Repouso: fundo `Canvas`, borda `Border`.
- O slot é `@Composable () -> Unit`. Chamador escolhe largura, altura, padding, alinhamento e rótulo.
- Estados públicos: selecionado e não selecionado; variante compacta.

### 6. NousCard

Wrapper de `Surface` de largura máxima com cantos arredondados.

```kotlin
@Composable
fun NousCard(content: @Composable () -> Unit)
```

- `fillMaxWidth()`, cantos de 18 dp, fundo `Surface`, borda de 1 dp em `Border`.
- Slot `@Composable () -> Unit`. Padding, título, seções, divisórias e controles internos são responsabilidade do consumidor.
- Demonstre largura limitada e conteúdo amplo, preservando a mesma regra de dimensionamento.

### 7. NousPrimaryButton

Wrapper da primitiva Material 3 `Button`. Encaminha `onClick`, `modifier`, `enabled` e slot `RowScope` diretamente.

```kotlin
@Composable
fun NousPrimaryButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit,
)
```

- Habilitado por padrão.
- `ButtonDefaults.buttonColors` personaliza fundo `NousColors.Olive` e conteúdo `MaterialTheme.colorScheme.onPrimary`.
- Cores desabilitadas, cantos, feedback e espaçamento internos seguem o Material 3 efetivamente resolvido.
- Consumidor fornece texto, ícone ou indicador de progresso; liga `enabled` à validade ou processamento.

### Vidro fosco

`NousTheme(darkTheme, glass: NousGlassStyle, content)` define o preset. `NousGlassHost(modifier, background, content)` grava o fundo e posiciona os controles por cima. Coloque os acionadores de menus em `content`.

A toolbar usa v?u de 92%, difus?o 0,50 e refra??o 0,15. Menus usam v?u de 96% e refra??o zero, com a mesma difus?o. O contorno tonal tem 1 dp. Cards, op??es e bot?o principal ficam opacos por padr?o. As sobrecargas dos cinco componentes recebem `glass: NousGlassOverride` antes do slot de conte?do (na toolbar, ap?s `contentDescription`). Campos omitidos herdam os valores do componente.

```kotlin
NousTheme(glass = NousGlassStyle()) {
    NousGlassHost(
        background = { ArticleContent() },
        content = {
            Box {
                TextButton(onClick = { expanded = true }) { Text("Mais a??es") }
                NousDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                    glass = NousGlassOverride(diffusion = 0.65f),
                ) {
                    DropdownMenuItem(
                        text = { Text("Compartilhar") },
                        onClick = { expanded = false },
                    )
                }
            }
        },
    )
}
```

Use `NousGlassOverride(enabled = false)` para for?ar a superf?cie s?lida ou `enabled = true` para ativar vidro em um componente opaco por padr?o. Android 12, aus?ncia de host, previews e `LocalReduceTransparency` usam a superf?cie opaca. Em fonte ampliada, mantenha os r?tulos leg?veis e verifique a rolagem do menu em uma janela de altura reduzida. Veja o exemplo compil?vel em `:sample`.

### 8. NousToolbarActionGroup

Grupo de ações em cápsula horizontal de vidro com superfície óptica compartilhada. Não é uma coleção de botões individuais: a superfície de vidro é contínua, sem divisórias internas por padrão, e cada ação ocupa uma fatia igual da cápsula.

```kotlin
@Composable
fun NousToolbarActionGroup(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    actions: List<NousToolbarAction>,
    selectedIndex: Int = -1,
    contentDescription: String? = null,
)

data class NousToolbarAction(
    val onClick: () -> Unit,
    val contentDescription: String? = null,
    val enabled: Boolean = true,
    val content: @Composable (Modifier, Boolean) -> Unit,
)
```

- A barra reserva ao menos 48 dp de altura e 48 dp de largura por ação quando o espaço permite. Use ícones de 20–22 dp.
- Formato: cápsula (canto = 22 dp).
- Largura adaptativa à quantidade de ações.
- `selectedIndex` aplica destaque cromático (`NousColors.OliveSoft`) na ação selecionada.
- Quando `enabled = false`, todas as ações ficam desabilitadas com opacidade reduzida.
- Usa Material 3 como fallback. Consumidores podem injetar um engine óptico (Glasmio) via `LocalNousToolbarOpticalEngine` para efeitos de backdrop sampling, refração e difusão, sem expor símbolos do Glasmio na API pública.

Exemplo de uso:

```kotlin
var selected by remember { mutableIntStateOf(-1) }
NousToolbarActionGroup(
    actions = listOf(
        NousToolbarAction(
            onClick = { selected = 0 },
            contentDescription = "Início",
        ) { modifier, enabled ->
            Icon(
                imageVector = Icons.Default.Home,
                contentDescription = null,
                modifier = modifier,
                tint = if (enabled) MaterialTheme.colorScheme.onSurface else Color.Unspecified,
            )
        },
        NousToolbarAction(
            onClick = { selected = 1 },
            contentDescription = "Buscar",
        ) { modifier, enabled ->
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                modifier = modifier,
                tint = if (enabled) MaterialTheme.colorScheme.onSurface else Color.Unspecified,
            )
        },
    ),
    selectedIndex = selected,
)
```

## Instalação e uso em outro projeto

Adicione `:designsystem` como dependência de projeto no módulo do consumidor:

```kotlin
// settings.gradle.kts (consumidor)
include("designsystem")
project(":designsystem").projectDir = file("../caminho/para/NOUS-Components/designsystem")
```

```kotlin
// build.gradle.kts do módulo consumidor
implementation(project(":designsystem"))
```

Exemplo mínimo de consumo:

```kotlin
NousTheme(darkTheme = false) {
    NousPrimaryButton(onClick = { salvar() }) {
        Text("Salvar")
    }
}
```

Com redução de transparência fornecida pelo consumidor:

```kotlin
NousTheme(darkTheme = dark) {
    CompositionLocalProvider(LocalReduceTransparency provides reduzir) {
        NousDropdownMenu(expanded = aberto, onDismissRequest = { aberto = false }) {
            DropdownMenuItem(text = { Text("Opção 1") }, onClick = { })
        }
    }
}
```

O consumidor mantém rótulos, estado das telas, encadeamento de callbacks, navegação e persistência.

## Estados e variações a testar

| Componente | Estados recomendados |
|------------|----------------------|
| `NousDropdownMenu` | Aberto/fechado, claro/escuro, transparência padrão e reduzida, acionador em repouso. |
| `NousOptionSurface` | Selecionada/não selecionada, padrão/compacta, nos dois temas. |
| `NousCard` | Largura restrita pelo pai, conteúdo curto e longo, padding do consumidor, fonte ampliada. |
| `NousPrimaryButton` | Habilitado/desabilitado, slot com texto, composição com ícone/indicador, callback somente quando habilitado. |
| `NousToolbarActionGroup` | 1/2/3/4 ações, claro/escuro, selecionado/repouso, desabilitado, fundo complexo, redução de transparência, RTL. |

## Licenças de terceiros

O módulo `:designsystem` depende do [Glasmio](https://github.com/NEORUAA/Glasmio) (Apache License 2.0) para efeitos ópticos de Liquid Glass.

| Dependência | Versão | Licença | Atribuição |
|-------------|--------|---------|------------|
| Glasmio (`io.github.neoruaa.glasmio:glasmio-glass`) | 0.1.4 | Apache 2.0 | [LICENSE](https://github.com/NEORUAA/Glasmio/blob/v0.1.4/LICENSE) — preservar avisos de copyright e licença; concessão expressa de patentes pelos contribuidores. |

O consumidor não precisa adicionar o Glísimo separadamente; ele é fornecido transitivamente via `:designsystem` (dependência `implementation`, não exposta na API pública).

## Documentação relacionada

- [Design.md](Design.md) — fundamentos visuais, tokens, cores, tipografia, anatomia dos componentes e matriz visual.
- [docs/HANDOFF.md](docs/HANDOFF.md) — handoff técnico, assinaturas, inventário de arquivos, versões e critérios de entrega.
- [docs/API.md](docs/API.md) — referência de API e exemplos compiláveis.
- [docs/PROMPT-AGENTE.md](docs/PROMPT-AGENTE.md) — instruções do agente responsável.
- [docs/referencias/](docs/referencias/) — índice de referências, pesquisa e PNGs de referência.
- [Wiki do GitHub](https://github.com/felipeolimadev/NOUS-Components/wiki) — catálogo de componentes e guias de uso.

## Regras de manutenção (AGENTS.md)

Sempre que um componente for adicionado, alterado ou removido em `:designsystem`:

1. Adicione o componente em `:designsystem` preservando o namespace `com.felipeserver.nous.designsystem`.
2. Crie um fixture independente em `:sample` usando somente a API pública.
3. Documente tokens e casos claro/escuro, selecionado/repouso, fonte ampliada e redução de transparência quando aplicável.
4. Atualize este README com o componente e como usá-lo.
5. Atualize a [wiki do GitHub](https://github.com/felipeolimadev/NOUS-Components/wiki) catalogando o componente e seu uso.
6. Revalide após mudanças na BOM ou no Material 3.
7. Registre um commit por rodada coerente e envie ao remoto privado.

---
Origem da migração: `NOUSReadItLater/designsystem` no SHA `be60a63c02a41c203dfbe71cbfd32c662353320f`. Repositório privado: `https://github.com/felipeolimadev/NOUS-Components` (branch `main`).
