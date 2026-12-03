# 01 — Análise do Produto e Auditoria do Projeto Nous

> **Data:** 2026-12-03  
> **Escopo:** Auditoria técnica, visual e de produto do repositório `NOUSReadItLater` (branch `liquid-glass`, commit `e5912a9`).  
> **Regra de evidência:** Todos os fatos arquiteturais, nomes de símbolos, tokens e problemas visuais abaixo foram verificados diretamente no código-fonte e em captura real do aplicativo em execução (`device-library.png`).

---

## 1. O que é o Nous (Identidade Real do Produto)

O **Nous** (`com.felipeserver.nous_readitlater`, v1.0.2) é um aplicativo Android **read-it-later e leitor editorial offline-first** focado em captura rápida, extração limpa de conteúdo web e leitura concentrada sem distrações.

### Propósito e problema que resolve
- **Problema:** Artigos longos, ensaios e notas encontrados durante o dia se perdem em abas abertas, feeds ruidosos ou apps carregados de anúncios, rastreadores e chrome de navegador.
- **Solução do Nous:** Capturar links (via *Share Sheet* do Android em `ShareOverlayActivity` ou entrada manual em `ManualLinkSheet`) ou textos livres, extrair o conteúdo principal localmente com múltiplas engines (`Klead` e `Readability4K + Xberg`), armazenar snapshots offline em SQLite (`ArticleDatabase` via Room v3) com miniaturas em cache (`ArticlePreviewStore`), e oferecer uma experiência de leitura tipográfica calma e configurável (`MarkdownArticle` com `EnrichedMarkdown` ou `Compose MP Markdown`).

### Funcionalidades verificadas no código
1. **Biblioteca (`LibraryScreen`)**: Lista cronológica agrupada por mês, card em destaque *"Continuar leitura"* com progresso persistido, filtros de leitura (`Todos`, `Não lidos`, `Lidos`), ordenação (`Mais recentes`, `Mais antigos`, `Título`), busca inline expansível no dock e gestos de deslize (`SwipeToDismissBox` para arquivar ou excluir com barra de desfazer).
2. **Arquivo (`ArchiveScreen`)**: Repositório de artigos arquivados com restauração ou exclusão definitiva (com diálogo de confirmação).
3. **Busca (`SearchScreen`)**: Busca dedicada com escopo filtrável (`Tudo`, `Títulos`, `Sites`) e campo flutuante posicionado por bounds.
4. **Leitor Editorial (`ArticleScreen`)**: Leitura em coluna centralizada (`widthIn(max = 620.dp)`), remoção automática de lead duplicado (`stripRedundantArticleLead`), chip de domínio clicável para abrir o original, indicador flutuante de progresso e tempo restante (`ReadingProgressIndicator`), folha de tipografia (`ReaderTypographySheetContent`: Serif vs. Sans, tamanho 14–22sp, entrelinha Compacto/Confortável/Amplo), troca de engine de extração em tempo real (`Klead` vs. `Readability4K + Xberg`) e troca de renderizador Markdown.
5. **Captura rápida (`ShareOverlayActivity` e `ManualLinkSheet`)**: Overlay translúcido ao compartilhar de outros apps e bottom sheet para colar/validar URLs HTTP(S).
6. **Ajustes (`SettingsScreen`)**: Tema (`Sistema`, `Claro`, `Escuro`), acessibilidade (`Reduzir transparência`) e calibragem óptica em tempo real da barra Glasmio (`Refração 0–100%`, `Legibilidade/Frost 0–100%`, presets `Sutil`, `Equilibrado`, `Intenso` e card de preview ao vivo).

### Público-alvo provável e emoções desejadas
- **Público:** Leitores habituais de ensaios longos, desenvolvedores, pesquisadores e profissionais que valorizam curadoria pessoal, privacidade/offline-first e conforto tipográfico.
- **Emoções que a interface deve transmitir:** Calma intelectual, foco silencioso, tatilidade editorial (papel e tinta), precisão instrumental e confiabilidade (o oposto de ansiedade de feed ou ostentação visual gratuita).

---

## 2. Auditoria Técnica e Arquitetural

### Stack atual
- **Plataforma:** Android puro (`minSdk = 29`, `targetSdk = 36`, `compileSdk = 37`), Jetpack Compose (`composeBom = "2026.09.00"`), Kotlin `2.4.21`, AGP `9.4.1`.
- **UI & Efeitos:** `androidx.compose.material3` (`1.5.0`, incluindo APIs experimentais do M3 Expressive como `HorizontalFloatingToolbar` e `FloatingToolbarDefaults`), `material-icons-extended`, `io.github.neoruaa.glasmio:glasmio-ui:0.1.4` (`GlasmioBackdrop`, `GlassSurface`, `NavigationGlassMaterial`), `coil-compose:3.6.0`.
- **Persistência e Extração:** `room` (`2.8.5`), `klead` (`1.0.2`), `readability4k` (`0.3.2`), `html-to-markdown-android` (`3.10.6`), `enriched-markdown-compose` (`0.3.0`), `multiplatform-markdown-renderer` (`0.45.0`).

### Achados críticos de arquitetura UI
1. **Monólito visual em `MainActivity.kt`:** O arquivo possui **4.838 linhas** concentrando navegação, estado global, todas as telas (`LibraryScreen`, `ArchiveScreen`, `SearchScreen`, `ArticleScreen`, `SettingsScreen`), sistema de vidro (`FloatingGlassContainer`, `SplitNavigationDock`, `CompactGlassHeader`), diálogos, iconografia customizada (`ReaderIconView`) e 18+ `@Preview`s.
2. **Acoplamento tema ↔ aplicação:** `ReaderColors` (`Color.kt`) e `NOUSReadItLaterTheme` (`Theme.kt`) vivem dentro de `app`, sem separação de tokens semânticos/componentes, sem `Shapes` customizados e sem tokens de espaçamento, elevação ou motion.
3. **Duplicação de infraestrutura de ícones:** Uso simultâneo de `Icons.Outlined.*` / `Icons.AutoMirrored.*` e um enum legado `ReaderIcon` + `ReaderIconView`.

---

## 3. Auditoria Visual e Inconsistências Identificadas

A análise estática do código e a inspeção da captura real do aparelho (`device-library.png`) revelam que o Nous sofre de uma **crise de identidade tripartite**, onde três linguagens competem entre si:

1. **Linguagem Editorial (Papel & Tinta):** Presente na paleta (`Canvas` `#F4F1E9` / `#20231E`, `Surface` `#FBF9F4` / `#292D26`, `Ink` `#252922` / `#F0EBDD`, `Olive` `#58664C` / `#B8C99F`, `Clay` `#944E37` / `#E2A087`), no ícone hexagonal do app e nas fontes serifadas de títulos.
2. **Apple Liquid Glass (`Glasmio`):** Presente no `SplitNavigationDock`, `CompactGlassHeader`, `ReaderTopActions`, `ReadingProgressIndicator`, `ContinueReadingOverlay` e `SearchFieldOverlay`, com refração, frost, bordas especulares e `CircleShape` (cápsulas iOS-like).
3. **Material 3 / Expressive padrão:** Presente em `AlertDialog`, `ModalBottomSheet`, `OutlinedTextField`, `DropdownMenu`, `Switch`, `Slider` e `Snackbar`.

### Lista de inconsistências concretas observadas

| Categoria | Evidência no código / tela | Impacto visual e funcional |
| :--- | :--- | :--- |
| **Bug de truncamento no Header** | `CompactGlassHeader` (`MainActivity.kt:2473`) fixa `pillWidth = 166.dp` quando `progress == 0f` com `padding(end = 56.dp)`. Na captura real, o badge `"4 para ler"` é cortado para um círculo exibindo apenas `"4"`. | Quebra de legibilidade e aparência inacabada no topo da tela principal. |
| **Geometria fragmentada (raios arbitrários)** | `18.dp` (cards e swipe), `20.dp` (ShareOverlay e Dialog), `28.dp` (ModalBottomSheet), `16.dp` (DropdownMenu), `14.dp` (FilterRow), `12.dp` (thumbnails e seletor de tema), `10.dp` (botões de filtro/ordenação e presets), `999.dp`/`CircleShape` (dock, badges, orbs). | Ausência de gramática geométrica unificada; componentes parecem vir de bibliotecas diferentes. |
| **Colisão de materiais no Dock** | No `SplitNavigationDock`, a aba selecionada (`Biblioteca`) usa preenchimento opaco `OliveSoft` dentro de uma cápsula de vidro refrativo `Glasmio`. Ao mesmo tempo, os orbs `Search` e `+` sobrepõem texto da lista (`"189 min · 2 dez."`) com legibilidade comprometida. | Vidro refrativo + pílula opaca geram ruído óptico; contraste insuficiente sobre texto rolável. |
| **Tratamento inconsistente de cards e modais** | *Continuar leitura* usa `GlassLevel.Real` (`0.5.dp` borda), enquanto *ArticleRow* usa `Surface` opaco (`1.dp` borda). Modais variam entre `Dialog` com `FloatingGlassContainer`, `AlertDialog` opaco do M3 e `ModalBottomSheet` com `0.94f` alpha. | Hierarquia espacial confusa: o usuário não distingue o que é flutuante do que é estrutural. |
| **Tokens de cor incompletos e hardcoded** | `Theme.kt:30` hardcoda `Color(0xFF252922)` para `onPrimary`. Erros usam ora `ReaderColors.Clay`, ora `MaterialTheme.colorScheme.error`. Não há tokens de estado (`Hover`, `Pressed`, `Focus`, `Disabled`) nem escala tonal. | Dificulta manutenção, alto contraste e reutilização em outros apps. |
| **Miniaturas sem integração de superfície** | Thumbnails com fundo branco puro (ex.: *Wait But Why* em `device-library.png`) criam blocos brilhantes agressivos sobre o canvas escuro `#20231E`. | Quebra o conforto visual noturno e a atmosfera editorial. |
| **Complexidade exposta ao usuário** | `SettingsScreen` expõe sliders técnicos de `Refração` e `Legibilidade (Glasmio)` para o usuário final, sinalizando falta de confiança em um padrão calibrado. | Transfere para o usuário uma decisão de design que deveria ser resolvida pelo sistema. |

---

## 4. Direção Estratégica para o Nous Design System (NDS)

### O que preservar
- **Atmosfera Editorial Orgânica:** A paleta terrosa/botânica quente (`Canvas` pergaminho / carvão quente, `Olive`, `Clay`, `Ink`) é genuinamente distinta de apps genéricos em azul/roxo SaaS.
- **Foco na Leitura:** Coluna tipográfica medida, remoção de ruído de CMS, controle tipográfico no leitor e arquitetura offline-first.
- **Ergonomia de polegar:** A ideia de concentração das ações principais na parte inferior (desde que resolvida sem cópia literal de iOS ou colisão com texto).

### O que abandonar
- **Mimetismo de iOS Liquid Glass (`Glasmio` como identidade primária):** Cápsulas e orbs circulares com refração pesada fazem o Nous parecer um clone de iOS 26 em cima de um app Material 3.
- **Valores hardcoded e raios inconsistentes** espalhados por `MainActivity.kt`.
- **Exposição de controles de shader** na tela de ajustes de produção (esses controles pertencem ao futuro **Nous Design Lab**, não ao usuário final).

### Oportunidade de assinatura visual
O Nous tem a chance de unir **precisão editorial/arquivística** (tipografia, proporção, papel/tinta, ritmo de leitura) com **materialidade tátil contemporânea** — onde qualquer efeito óptico (se mantido) serve estritamente à hierarquia de leitura e foco, nunca como ornamento que compete com o texto.

## Evidência visual da linha de base

A captura histórica da biblioteca em aparelho, `docs/design/previews/baseline-library-device.png` no NOUSReadItLater, mostra o cabeçalho com o rótulo cortado, os cards com miniaturas e metadados e a sobreposição dos controles inferiores. O SHA do APK instalado não foi obtido. Os apontamentos sobre as demais telas vêm da inspeção do código na branch `liquid-glass`, em `e5912a9`. Para as referências da biblioteca extraída, consulte o [índice de previews](README.md).
