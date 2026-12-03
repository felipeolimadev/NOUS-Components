# Handoff — Biblioteca de componentes do Nous

## Objetivo e decisão de produto

Criar uma biblioteca Android independente com API pública e reutilizável por outros apps Compose. A referência é a UI atual do Nous, que o usuário aprovou ao ver os nove previews da padronização. O redesign anterior foi descartado. A extração deve preservar cores, tipografia, formas, dimensões, transparência, ordem visual e interações dos fluxos existentes.

O usuário pediu este handoff e um prompt para o próximo agente. A biblioteca ainda precisa ser implementada.

## Base de trabalho

- Workspace `C:\Users\Felipe CPD\AndroidStudioProjects\NOUSReadItLater`, branch `liquid-glass`, HEAD `e5912a93da7b439551b83d8c2b34e6baaa114b1f` no momento deste handoff. O worktree separado `C:\Temp\NOUSReadItLater-main` está na branch `main`.
- A implementação atual está no worktree `liquid-glass`, em mudanças **unstaged** de `MainActivity.kt`, `ManualLinkSheet.kt` e `ShareOverlayActivity.kt`, mais o arquivo **não rastreado** `CaptureUiComponents.kt`. Os quatro arquivos ficam em `app/src/main/java/com/felipeserver/nous_readitlater/`. O diff staged desse escopo está vazio.
- Comece com `git worktree list`, `git status --short`, diffs staged e unstaged e inspeção dos arquivos não rastreados pertinentes. A extração depende desse estado local. Um clone ou worktree criado apenas a partir do HEAD não inclui a padronização.
- `settings.gradle.kts` inclui apenas `:app`. O app usa `compileSdk = 37`, `minSdk = 29` e o catálogo de versões em `gradle/libs.versions.toml`. Confirme a configuração antes de editar.
- Os documentos `01-product-analysis.md` a `04-technical-research.md` registram auditoria e pesquisa. A captura `docs/design/previews/baseline-library-device.png` mostra a biblioteca anterior em aparelho. Use as decisões desta página e os previews da padronização como referência da extração.

## O que já existe

| Componente atual | Uso | Contrato que deve ser preservado |
| --- | --- | --- |
| `ReaderDropdownMenu` em `MainActivity.kt` | Filtro e ordenação da biblioteca, menu de opções do leitor | Recebe `expanded: Boolean`, `onDismissRequest: () -> Unit` e `content: @Composable ColumnScope.() -> Unit`. Preservar raio de 16 dp, borda de 1 dp, sombra de 6 dp, cores do vidro e caminho opaco para redução de transparência. Os itens e callbacks permanecem nas telas. |
| `ReaderOptionSurface` em `MainActivity.kt` | Família tipográfica, entrelinha, tema e presets do Glasmio | Recebe `selected: Boolean`, `onClick: () -> Unit`, `modifier: Modifier`, variante compacta e slot de conteúdo. Preservar semântica de seleção, raios de 12/10 dp e bordas de 1,25/1 dp conforme a variante. Alturas de 48/42/40 dp vêm dos chamadores. |
| `SettingsCard` em `MainActivity.kt` | Aparência, redução de transparência e configuração da barra | Preservar a superfície, largura, raio de 18 dp e borda de 1 dp. O conteúdo e o padding interno são definidos pelo consumidor. |
| `CapturePrimaryButton` em `CaptureUiComponents.kt` | Salvar link em `ManualLinkSheet.kt` e tentar novamente em `ShareOverlayActivity.kt` | Recebe `onClick: () -> Unit`, `modifier: Modifier`, `enabled: Boolean` e `content: @Composable RowScope.() -> Unit`. Preservar o Button Material 3, as cores, o texto e indicador fornecidos pelo chamador e as dimensões de cada fluxo. |

`ui/theme/Color.kt` centraliza as paletas por `CompositionLocal`. `ui/theme/Theme.kt` aplica o Material 3 e a tipografia. `LocalReduceTransparency` está em `MainActivity.kt` e também é usado na captura compartilhada e nas superfícies do app. Mantenha o valor padrão e a propagação já existentes. As preferências e a persistência pertencem ao app.

## Implementação recomendada

1. Criar o módulo Gradle Android Library `:designsystem` com namespace próprio, por exemplo `com.felipeserver.nous.designsystem`, alinhado ao catálogo de versões e ao nível de API do projeto. `:app` passa a consumir `project(":designsystem")`. O módulo deve poder ser consumido por um app Android Compose sem depender de `:app`.
2. Extrair as quatro famílias acima com nomes públicos que descrevam sua função, por exemplo `NousDropdownMenu`, `NousOptionSurface`, `NousCard` e `NousPrimaryButton`. Fornecer um tema ou contrato de tokens que dê os mesmos defaults e permita que outro app use os componentes. Escolher entre mover os fundamentos relevantes ou adaptar o tema do app para fornecê-los. Evitar manter duas fontes de verdade para as cores extraídas.
3. Migrar os chamadores existentes, removendo as implementações substituídas. Manter no app os rótulos, validação de links, estados de tela, persistência, navegação, negócio e integrações específicas do leitor. O menu existente usa cores de vidro, mas sua extração não exige migrar o motor Glasmio.
4. Documentar como incluir o módulo, aplicar o tema, usar as quatro famílias e propagar a redução de transparência. Incluir um exemplo autocontido com imports públicos, sem símbolos de `:app`.

Escopo de código esperado: `designsystem/**`, `settings.gradle.kts`, `app/build.gradle.kts`, catálogo de versões ou build raiz somente se necessário, os quatro arquivos de origem e `app/src/main/java/com/felipeserver/nous_readitlater/ui/theme/` caso a integração do tema exija mudança. Reutilize as versões atuais. Redesign, catálogo completo, publicação Maven, versão release, migração geral do Glasmio e refatorações de domínio ficam fora desta entrega.

## Verificação e evidências

- Comparar o diff com a implementação atual, incluindo valores visuais, slots, modificadores, ordem de semântica e callbacks. Confirmar que `:designsystem` não depende de `:app` e que a API pública atende ao exemplo.
- A linha de base foi compilada para o render e os nove PNGs foram inspecionados via Android CLI com árvores de componentes. O diretório local é `$env:TEMP\nous-component-standardization\com\felipeserver\nous_readitlater`. Se indisponível, regenere os previews da base antes da extração. Não use a captura antiga de aparelho para comparação de pixels com layoutlib.
- Revalidar `MainActivityKt.{MainActivityPreview,ArticleReaderEditorialPreview,ReaderTypographyOptionsPreview,SettingsGlasmioPreview,SettingsReduceTransparencyLightPreview,SettingsReduceTransparencyDarkPreview}`, `ManualLinkSheetKt.{ManualLinkSheetLightPreview,ManualLinkSheetDarkPreview}` e `ShareOverlayActivityKt.ShareOverlayRetryPreview`. O prefixo é `com.felipeserver.nous_readitlater`. Renderizar, abrir os PNGs e conferir dimensões, aparência e seleção. Compare com as imagens da mesma configuração de render.
- Os previews anteriores exercitaram os controles de abertura, mas **não renderizaram os menus expandidos** nem verificaram interações em aparelho. Inclua evidência direcionada para o menu normal e com redução de transparência, usando preview do estado aberto ou simulator se o renderer não capturar o popup. Declare quaisquer limitações reais.
- Usar Compose Preview MCP quando disponível. Se o manifesto estiver desatualizado, seguir o fluxo da skill e usar o Android CLI oficial como alternativa. Já funcionou com o argumento `'?app'`, `--component-tree` e saída temporária. Nesta máquina o executável foi encontrado em `C:\Users\Felipe CPD\.android\bin\android-cli.exe`, com SDK local em `C:\Users\Felipe CPD\AppData\Local\Android\Sdk`.
- Executar `git diff --check` e observar também os arquivos novos. A etapa de render não substitui teste em aparelho. Builds completos Android seguem a VM descrita no `AGENTS.md`. O pedido atual não inclui APK, publicação, commit ou push.
- Na entrega, indicar arquivos e APIs públicas, chamadores migrados, comandos e evidência visual, diferenças encontradas, validações pendentes e o estado do worktree.

## Delegação se solicitada

O papel recomendado para a implementação é Android/Jetpack Compose. Se houver delegação autorizada, as opções citadas na sessão foram GPT‑6.2 Astra para arquitetura e revisão, GPT‑6.2 Sol para implementação e GPT‑6.1 Terra para inspeção visual. Confira a disponibilidade na sessão de destino. Dê um único dono para `MainActivity.kt` e sequencie arquitetura, implementação e comparação visual quando dependerem do mesmo código.
