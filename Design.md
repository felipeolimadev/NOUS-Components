# Design — NOUS Components

## Referência visual

Esta é a especificação de design para portar e reutilizar os quatro componentes aprovados no NOUSReadItLater. A referência de implementação é `designsystem/` no commit `be60a63c02a41c203dfbe71cbfd32c662353320f` da branch `liquid-glass`. Os PNGs foram renderizados a partir dessa integração. [Galeria e procedência das referências](docs/referencias/README.md)

A identidade combina superfícies claras com tom de papel, superfícies escuras de matiz verde, acento oliva para ações e seleção, títulos editoriais com serifa e controles com tipografia do sistema. O contraste e o contorno dão forma às superfícies. O menu usa um fundo translúcido sobre o conteúdo ou um fundo opaco quando a preferência de redução de transparência está ativa.

Ao reutilizar um componente, mantenha a distinção entre:

- **Tema.** `NousTheme` instala as cores e a tipografia. `NousColors` disponibiliza os tokens da paleta ativa.
- **Componente.** O wrapper fixa as escolhas indicadas nesta especificação e encaminha o restante à primitiva Material 3. Os defaults vindos do Material devem ser verificados quando a dependência mudar.
- **Composição do consumidor.** A tela fornece rótulos, estado, posição, espaçamento, conteúdo dos slots, navegação e consequências do clique. Os exemplos do NOUS demonstram uma composição possível.

O [handoff técnico](docs/HANDOFF.md) contém as assinaturas, o inventário de arquivos, as versões, o processo de migração e os critérios de entrega. O [exemplo Kotlin da origem](docs/referencias/README-MODULO-ORIGINAL.md) usa as quatro famílias e pode servir como ponto de partida para uma prova de consumo independente.

## Fundamentos visuais e comportamento do tema

### Cores

As cores abaixo são RGB hexadecimal e, quando indicado, alpha do token original. A linha de base usa valores Kotlin em ARGB; mantenha o código como fonte de verdade.

| Token | Claro | Escuro | Papel observado |
| --- | --- | --- | --- |
| `Canvas` | `#F4F1E9` | `#20231E` | Fundo e opção em repouso |
| `Surface` | `#FBF9F4` | `#292D26` | Superfícies, cards e `onPrimary` claro |
| `Muted` | `#ECE9E0` | `#32372F` | Variante de superfície |
| `Ink` | `#252922` | `#F0EBDD` | Conteúdo principal |
| `Secondary` | `#64675F` | `#C1C2B7` | Conteúdo secundário |
| `Tertiary` | `#5C5E56` | `#A4A69B` | Conteúdo terciário |
| `Olive` | `#58664C` | `#B8C99F` | Cor primária, botão e contorno selecionado |
| `OliveSoft` | `#E4E8DB` | `#3B4634` | Fundo da opção selecionada |
| `Clay` | `#944E37` | `#E2A087` | Cor secundária no Material |
| `Border` | `#DFDDD4` | `#484D43` | Bordas neutras e `outline` |
| `Offline` | `#536B53` | `#B5CBAF` | Tom de estado offline exposto ao consumidor |
| `OfflineSoft` | `#E5EBE1` | `#354238` | Fundo de estado offline |
| `GlassVeil` | `#FBF9F4` / 0,68 | `#1E211C` / 0,58 | Véu padrão. O menu substitui seu alpha |
| `GlassVeilDense` | `#FBF9F4` / 0,88 | `#1E211C` / 0,80 | Véu denso. O menu opaco substitui seu alpha |
| `GlassHighlightTop` | `#FFFFFF` / 0,88 | `#FFFFFF` / 0,22 | Realce superior. A borda do menu substitui seu alpha |
| `GlassHighlightBottom` | `#DFDDD4` / 0,78 | `#484D43` / 0,78 | Realce inferior |
| `GlassInnerTop` | `#FFFFFF` / 0,45 | `#FFFFFF` / 0,10 | Realce interno superior |
| `GlassShadow` | `#000000` / 0,08 | `#000000` / 0,30 | Cor de sombra de vidro exposta ao consumidor |
| `GlassScrim` | `#000000` / 0,20 | `#000000` / 0,40 | Sobreposição de fundo |
| `GlassAccent` | `#E4E8DB` / 0,30 | `#3B4634` / 0,40 | Acento de vidro |

`NousTheme` seleciona a paleta e instala `MaterialTheme`. `NousColors` acessa a paleta por `CompositionLocal` com fallback claro. Para obter um tema coerente, envolva o consumo em `NousTheme` e deixe o sistema escolher ou passe `darkTheme` explicitamente. O mapeamento Material é `primary = Olive`, `onPrimary = Surface` no claro e `#252922` no escuro, `secondary = Clay`, `background = Canvas`, `onBackground = Ink`, `surface = Surface`, `onSurface = Ink`, `surfaceVariant = Muted`, `onSurfaceVariant = Secondary` e `outline = Border`. Os demais papéis seguem os esquemas Material usados pela base.

`LocalReduceTransparency` tem default `false` e é fornecido separadamente pelo consumidor, com `CompositionLocalProvider`. Ele afeta o menu da biblioteca e pode ser lido por superfícies do app. A preferência, sua persistência e a configuração do motor Glasmio permanecem em quem consome a biblioteca.

### Tipografia

| Papel | Família e peso | Tamanho / entrelinha (sp) | Espaçamento (sp) |
| --- | --- | --- | --- |
| `displaySmall` | Serif, normal | 36 / 42 | −0,7 |
| `headlineLarge` | Serif, normal | 34 / 40 | −0,5 |
| `headlineMedium` | Serif, normal | 24 / 30 | Conforme TextStyle |
| `titleLarge` | Padrão, medium | 20 / 27 | Conforme TextStyle |
| `titleMedium` | Padrão, medium | 16 / 22 | Conforme TextStyle |
| `titleSmall` | Padrão, semibold | 14 / 20 | Conforme TextStyle |
| `bodyLarge` | Padrão | 16 / 24 | Conforme TextStyle |
| `bodyMedium` | Padrão | 14 / 20 | Conforme TextStyle |
| `bodySmall` | Padrão | 12 / 17 | Conforme TextStyle |
| `labelLarge` | Padrão, semibold | 13 / 18 | Conforme TextStyle |
| `labelMedium` | Padrão, medium | 12 / 16 | 0,20 |
| `labelSmall` | Padrão, medium | 12 / 16 | 0,25 |

Os estilos restantes seguem os defaults de `Typography`. Preferências de fonte e entrelinha específicas do conteúdo do leitor pertencem ao app. Documente o contraste e a legibilidade observados nas composições, especialmente sob fundo variável e em escala de fonte ampliada.

## Especificação dos componentes

### Menu suspenso

- Primitiva Material 3 `DropdownMenu`. Cantos arredondados de 16 dp, borda de 1 dp e sombra de 6 dp. A borda usa `GlassHighlightTop.copy(alpha = 0.72f)`.
- Fundo padrão em `GlassVeil.copy(alpha = 0.92f)`. Com redução de transparência, `GlassVeilDense.copy(alpha = 1f)`. `copy(alpha = ...)` **substitui** o alpha original. Nos dois temas, os tokens do véu normal e denso compartilham o RGB base dentro do mesmo tema.
- O valor de `expanded` é controlado pelo consumidor. O popup recebe `onDismissRequest` e entrega o slot `ColumnScope` ao Material. O app decide como abrir, fechar e reagir à seleção de um item. O menu usa composição de cor translúcida, com o mecanismo de popup do Material.
- Exemplo reutilizável deve colocar o acionador e o menu no mesmo contêiner de ancoragem. As opções, rótulos de acessibilidade, seleção e ordem de callbacks pertencem ao consumidor. Teste fechar por ação e por cancelamento e mostre menus expandidos nos dois estados de opacidade.

### Superfície de opção

- Primitiva `Surface` clicável. A semântica do wrapper acrescenta `selected` ao `modifier` recebido. A chamada de clique vem do consumidor, que também mantém a seleção e a exclusividade quando necessário.
- Cantos de 12 dp na variante padrão e 10 dp na compacta. A borda tem 1,25 dp somente quando selecionada e padrão. Todos os outros cruzamentos têm borda de 1 dp.
- Selecionada usa fundo `OliveSoft` e borda `Olive`. Em repouso, fundo `Canvas` e borda `Border`. A regra de cores vale nas duas variantes.
- O slot é `@Composable () -> Unit`. Os chamadores escolhem largura, alturas, padding, alinhamento e rótulo. A origem usa alturas de 48, 42 e 40 dp em diferentes usos. Verifique o ponto de uso antes de documentar uma altura como exemplo. O wrapper tem os estados públicos selecionado e não selecionado e a variante compacta. Mantenha a semântica em todos os cruzamentos.
- Na documentação, distinga altura visual de área de toque e mostre o que o consumidor deve verificar em escala de fonte alta. Preserve os tamanhos da base na primeira migração.

### Card de Ajustes

- Primitiva `Surface` de largura máxima disponível com `fillMaxWidth()`, cantos de 18 dp, fundo `Surface` e borda de 1 dp em `Border`.
- O slot é `@Composable () -> Unit`. Padding, título, seções, divisórias e controles internos são responsabilidade do consumidor. A superfície fornece o contêiner e funciona conforme as restrições do pai. Demonstre largura limitada e conteúdo amplo, preservando a mesma regra de dimensionamento.
- Usos da origem incluem aparência, redução de transparência e presets da barra. O switch, os sliders e o preview do Glasmio são conteúdo do app. O slot também pode receber conteúdo simples ou controles Material em outros apps.

### Botão primário

- Primitiva Material 3 `Button`. `onClick`, `modifier`, `enabled` e slot `RowScope` são encaminhados diretamente. Habilitado por padrão.
- `ButtonDefaults.buttonColors` personaliza o fundo para `NousColors.Olive` e o conteúdo para `MaterialTheme.colorScheme.onPrimary`. As cores desabilitadas, cantos, feedback e espaçamento internos seguem o Material 3 efetivamente resolvido pela versão da base. Evite inferir medidas a partir de um único PNG ou codificar um valor que o wrapper não define.
- Os fluxos de origem definem tamanhos diferentes. O consumidor fornece texto, ícone ou indicador de progresso e liga o estado `enabled` à validade ou ao processamento. A biblioteca fornece o botão e sua semântica Material. Teste estado habilitado, desabilitado, clique e conteúdo composto.

### Grupo de ações da toolbar (NousToolbarActionGroup)

- Primitiva óptica compartilhada (Liquid Glass via Glasmio) com fallback Material 3 `Surface` + `RoundedCornerShape(22.dp)` para cápsula de 44 dp de altura.
- `NousToolbarActionGroup(modifier, enabled, actions, selectedIndex, contentDescription, opticalEngine)` — ações variáveis via `List<NousToolbarAction>`, cada uma com `onClick`, `contentDescription`, `enabled` e slot de conteúdo `@Composable (Modifier, Boolean) -> Unit`.
- `NousToolbarAction` é uma data class pública; não expor símbolos internos do Glasmio ao consumidor.
- `NousToolbarOpticalEngine` (sealed interface) + `LocalNousToolbarOpticalEngine` (CompositionLocal) permitem injeção de engine óptico; `object Fallback` é o fallback quando o Glasmio não está disponível.
- Altura padrão da cápsula: 44 dp. Área interativa mínima por ação: 48 × 48 dp (acessibilidade Android). Ícones: 20–22 dp. Largura se adapta à quantidade de ações; sem dimensões fixas.
- Formato: cápsula. Material: Liquid Glass Regular. Diffusion padrão: 0.5f. Divisórias internas: nenhuma por padrão. Alinhamento: centralizado. Cor padrão: token semântico de conteúdo.
- Estados: `enabled` / `disabled` por ação, `selectedIndex` para destaque visual, feedback individual por toque, highlight localizado, animações de pressão/liberação via engine óptico.
- Acessibilidade: `contentDescription` por ação, semântica para leitores de tela, navegação por teclado/foco, suporte a redução de transparência e redução de movimento, layout RTL.
- Tema: herda automaticamente do `NousTheme` do consumidor. Não codifica cores específicas do app.
- Backdrop: requer superfície atrás da cápsula para refração/blur; fallback coerente em dispositivos sem suporte a shaders.
- minSdk 31 (requisito do Glasmio `glasmio-core:0.1.4`).

## Como compor nos seus projetos

| Situação | Componente e composição | Responsabilidade do app |
| --- | --- | --- |
| Selecionar um critério de ordenação | Contêiner de ancoragem com acionador e `NousDropdownMenu`. Mostre as opções no slot de coluna | Manter a expansão e a escolha, fechar após a seleção conforme o fluxo e fornecer rótulos de abertura e itens |
| Exibir alternativas de estilo | `NousOptionSurface` dentro da organização da tela. Use a variante padrão nos controles maiores e a compacta quando a composição exigir | Organizar as opções, manter seleção consistente, dar contexto ao grupo e definir as dimensões dos itens |
| Agrupar controles relacionados | `NousCard` com uma coluna que fornece título, conteúdo e padding | Organizar a hierarquia e permitir que o conteúdo cresça com texto e fonte maior |
| Executar a ação principal | `NousPrimaryButton` com texto, ou texto combinado com ícone/indicador no slot de linha | Definir disponibilidade e estado pendente, manter o rótulo compreensível e encaminhar o callback à ação efetiva |
| Agrupar ações de toolbar | `NousToolbarActionGroup` com cápsula de Liquid Glass contendo `NousToolbarAction` itens | Fornecer ícones, rótulos de acessibilidade, callbacks e estado enabled/disabled por ação |

Confira estes detalhes ao adaptar:

- **Leitura e foco.** Forneça rótulos claros ao acionador do menu e a controles que usam apenas ícone. Confirme que o leitor de tela anuncia texto, seleção e estado desabilitado. A opção expõe seleção e clique, e a tela dá contexto ao grupo. Ao testar o popup, verifique cancelamento e retorno à interação com a tela.
- **Tamanho e texto.** Use dimensões do consumidor que comportem rótulos longos e fonte ampliada. Diferencie a altura visual da área de toque. Verifique corte, sobreposição e alinhamento. Ao ajustar o espaçamento do conteúdo do slot, preserve o raio, a borda e as regras de fundo do componente.
- **Redução de transparência.** Forneça `LocalReduceTransparency` acima do menu. A preferência troca o fundo do menu por um preenchimento opaco. A expansão, os itens, a borda e a sombra seguem o mesmo contrato.
- **Contraste real.** Avalie texto e contornos sobre os fundos usados pelo app. Observe os dois temas e os dois estados do menu sobre fundo contrastante. As referências mostram o tratamento da origem, e a validação de contraste e acessibilidade do novo catálogo deve ser registrada quando executada.

## Referências de uso e matriz visual

| Componente | Referência da origem | Casos para renderizar no projeto independente |
| --- | --- | --- |
| Menu | [Aberto translúcido em claro](docs/referencias/previews/NousExpandedGlassMenuPreview_0.png) e [aberto opaco em escuro](docs/referencias/previews/NousExpandedOpaqueMenuPreview_0.png) | Aberto no tema claro e no escuro, cada um com transparência padrão e reduzida, mais acionador em repouso |
| Opção | [Tipografia do leitor](docs/referencias/previews/ReaderTypographyOptionsPreview_0.png) e [presets em Ajustes](docs/referencias/previews/SettingsGlasmioPreview_0.png) | Padrão e compacta, ambas selecionadas e em repouso, nos dois temas. Verifique largura estreita e fonte ampliada |
| Card | [Ajustes no claro](docs/referencias/previews/SettingsReduceTransparencyLightPreview_0.png) e [Ajustes no escuro](docs/referencias/previews/SettingsReduceTransparencyDarkPreview_0.png) | Largura restrita pelo pai, conteúdo curto e longo, padding fornecido pelo consumidor e rótulos com fonte ampliada |
| Botão | [Adicionar link](docs/referencias/previews/ManualLinkSheetLightPreview_0.png) e [tentar novamente](docs/referencias/previews/ShareOverlayRetryPreview_0.png) | Habilitado, desabilitado e conteúdo composto. Confira `onPrimary` nos dois temas e o encaminhamento do clique |
| Grupo de ações da toolbar | Previews próprios em `designsystem/src/main/java/com/felipeserver/nous/designsystem/NousToolbarActionGroupPreviews.kt` | 1–4 ações, claro/escuro, selecionado, desabilitado, fundo complexo, redução de transparência, RTL |

Os nove previews originais comparáveis ficaram idênticos pixel a pixel à linha de base aprovada após a extração dentro do app. Os dois PNGs de popup tiveram inspeção visual, e a Android CLI omitiu os itens do popup na árvore exportada. A matriz acima descreve verificações a executar no projeto independente. Ao comparar pixels, mantenha conteúdo, tema, densidade, dimensões e configuração de render equivalentes. Registre resultados de preview e de interação em aparelho separadamente.
