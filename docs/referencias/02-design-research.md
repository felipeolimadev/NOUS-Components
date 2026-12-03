# 02 — Pesquisa de Design: Sistemas, Linguagens Visuais e Psicologia Perceptual

> **Data:** 2026-12-03  
> **Escopo:** Síntese crítica de sistemas de design modernos, linguagens visuais contemporâneas e fundamentos de psicologia cognitiva/ergonomia aplicáveis ao **Nous Design System (NDS)**.  
> **Nota epistêmica:** Observações sobre especificações oficiais e estudos publicados estão diferenciadas de inferências arquiteturais para o NDS.

---

## 1. Matriz Comparativa de Sistemas de Design

| Sistema | Organização de Tokens | Superfícies & Profundidade | Forma & Geometria | Motion & Interação | O que aproveitar no NDS | O que evitar no NDS |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **Apple HIG / Liquid Glass (iOS 26)** | Tokens semânticos por material (`.regular`, `.clear`), `Reduce Transparency`, `Increase Contrast`. | Lente óptica física (`Backdrop` + refração especular + brilho giroscópico). Separação estrita entre camada flutuante de navegação e conteúdo. | Cápsulas concêntricas (`Capsule`), cantos contínuos ($G^2$ superelipses). | Springs responsivos, morphing fluido de cápsulas para busca/menus. | Separação rigorosa de camadas (vidro **nunca** em cards de conteúdo); suporte nativo a *Reduce Transparency*; continuidade de cantos. | Translucidez excessiva que derruba contraste WCAG; refração com brilho contínuo que distrai da leitura; cópia literal de cápsulas iOS. |
| **Material 3 & M3 Expressive** | Sistema tonal **HCT** (Hue, Chroma, Tone) com papéis semânticos (`surfaceContainerLowest..Highest`). | Elevação tonal + sombra sutil. M3E adiciona contraste emocional e hierarquia de foco. | Raios ampliados (`20dp`, `32dp`, `48dp`), 35+ formas decorativas e morphing (`androidx.graphics.shapes`). | **Motion Physics:** Springs com rigidez/amortecimento (`Standard` vs `Expressive` com overshoot). | Espaço perceptual **HCT/OKLCH** para garantir contraste matemático; esquema de motion `Standard` (sem bounce exagerado para leitura); infraestrutura de acessibilidade Compose. | Formas decorativas lúdicas/assimétricas em excesso que infantilizam um leitor editorial; tokens M3 padrão sem identidade própria. |
| **IBM Carbon** | 3 camadas rigorosas + **Layering Tokens** (`$layer-01..03`) e **Contextual Tokens**. | Alternância de luminância (no escuro, cada camada sobe um degrau de claridade; sem depender de sombras). | Cantos retos/técnicos (`0–4px`), grade modular rígida. | Funcional, rápido, curvas de desaceleração curtas. | Modelo de **Layering Tokens** por aninhamento (superfície dentro de superfície adapta automaticamente sem hardcoding). | Estética fria/corporativa excessivamente quadrada para leitura pessoal. |
| **Atlassian Design System** | Nomenclatura `foundation.property.modifier`; 4 níveis (`Sunken`, `Default`, `Raised`, `Overlay`). | Distinção estrita entre superfícies estruturais opacas (`elevation.surface.*`) e preenchimentos neutros transparentes. | Raios moderados (`3–12px`), bordas nítidas. | Direto, sem overshoot. | Taxonomia clara de 4 níveis (`Sunken` / `Base` / `Raised` / `Overlay`) e regra estrita de opacidade para superfícies estruturais. | Complexidade de tokens voltada a web enterprise. |
| **Microsoft Fluent 2** | Divisão limpa `Global` → `Alias` (Neutrals, Brand, Status). | `Mica` (amostragem sutil do fundo em janelas) vs `Acrylic` (transientes/menus). | Raios suaves (`4–8px`), foco em alinhamento e densidade. | Curvas rápidas e precisas. | Distinção semântica entre material ambiente de fundo vs material transiente de overlay. | Dependência de efeitos de desktop que não escalam bem em listas roláveis mobile. |
| **Samsung One UI** | Tokens de sistema voltados a ergonomia e continuidade (dobráveis/telas grandes). | Zoneamento ergonômico (**Viewing Area** no topo vs **Interaction Area** no alcance do polegar); *Quiet Surfaces* em cards agrupados. | Raios generosos e orgânicos (`24–26dp` em blocos). | Fluido e previsível. | **Ergonomia de polegar** (ações principais na base, títulos amplos/respiráveis no topo) e *Quiet Surfaces* em Ajustes. | Blocos pesados que desperdiçam largura útil no leitor editorial. |
| **Shopify Polaris / Adobe Spectrum 2 / Radix Themes** | Polaris: semântica multi-marca; Spectrum 2: governança multiplataforma; Radix: escala de 12 passos por matiz com papel funcional fixo (1–2 fundo, 3–5 UI, 6–8 bordas, 9–10 sólido, 11–12 texto). | Hierarquia via escala numérica previsível e bordas hairline. | Consistente por densidade. | Discreto. | **Escala tonal de 12 passos estilo Radix** (cada passo tem contrato funcional e de contraste garantido) + governança de 3 camadas. | Paletas web-centric sem consideração de papel/tinta mobile. |

---

## 2. Análise Crítica de Linguagens Visuais Contemporâneas

- **Editorial Design & Expressive Minimalism:** Funcionam excepcionalmente bem para leitura porque subordinam a UI ao texto (tipografia como estrutura, ritmo vertical, margens generosas). Risco: parecer estático ou "seco" demais se não houver feedback tátil claro.
- **Liquid Glass & Contextual Translucency:** A crítica documentada pela Nielsen Norman Group e pela comunidade de acessibilidade sobre o iOS 26 mostra que **quando o vidro tenta imitar vidro real demais, ele herda os defeitos do vidro real**: reflexo, ruído de fundo e queda de contraste WCAG. No Nous, vimos exatamente isso na captura real (`device-library.png`), onde o texto `"189 min · 2 dez."` vaza pelos orbs inferiores.
- **Tactile / Paper-Inspired Soft UI (sem Neumorphism):** Neumorphism puro falha em acessibilidade (baixo contraste de bordas). Já o **tactile flat** com micro-contraste de luminância, bordas hairline nítidas e grain/textura sutil (2–4%) cria calor humano e legibilidade superior.
- **Organic Motion & Ambient Computing:** Movimento guiado por física (springs criticamente amortecidos, sem bounce infantil) comunica peso e continuidade espacial sem distrair.

---

## 3. Psicologia Perceptual e Ergonomia Mobile Aplicadas ao Nous

1. **Princípios da Gestalt:**
   - *Proximidade:* Metadados de um artigo (fonte + tempo de leitura + data) devem formar um grupo coeso, claramente separado do título e do card adjacente.
   - *Semelhança e Figura-Fundo:* Controles interativos precisam de separação inequívoca do texto editorial; superfícies transparentes sem scrim/borda violam figura-fundo.
2. **Lei de Fitts e Ergonomia de Polegar:**
   - Alvos mínimos de toque $\ge 48\text{dp} \times 48\text{dp}$ (WCAG 2.5.8 e Android Accessibility). Ações frequentes (navegação, busca, adicionar link, ações do leitor) devem morar na zona inferior ou nos cantos alcançáveis, sem colidir com o conteúdo rolável.
3. **Lei de Hick e Carga Cognitiva:**
   - Reduzir escolhas simultâneas na tela principal. Expor controles de shader ao usuário final em Ajustes aumenta carga cognitiva desnecessária; na leitura, o chrome deve recuar.
4. **Tipografia e Legibilidade (WCAG 2.2):**
   - **Medida (comprimento de linha):** 45–75 caracteres por linha (atualmente `widthIn(max = 620.dp)` no `ArticleScreen` acerta nisso em tablets, mas em celulares de 360–412dp depende do padding horizontal de `24.dp`).
   - **Entrelinha:** `1.4x–1.6x` para corpo de texto; **WCAG 1.4.12** exige que aumentos de espaçamento e **Font Scaling** não quebrem nem trunquem rótulos (como ocorreu no badge `"4 para ler"` do header atual).
   - **Contraste:** Mínimo `4.5:1` para texto normal e `3:1` para texto grande/ícones — verificado **após** composição final de camadas translúcidas.

---

## 4. Fontes Consultadas

- Material Design 3 & Expressive (`material.io`, `design.google`, `android.com` — 2025/2026)
- Apple Liquid Glass & NNG Usability Critique (`nngroup.com`, `medium.com`, `liquidglassdesign.com` — 2025/2026)
- IBM Carbon Layering (`carbondesignsystem.com`), Atlassian Elevation (`atlassian.design`), Radix Colors (`radix-ui.com`), Fluent 2 (`microsoft.design`), Adobe Spectrum (`adobe.com`), Samsung One UI (`samsung.com`)
- W3C WCAG 2.2 (`w3.org`) e Gestalt/Fitts/Hick em leitura mobile.

### Evidências consultáveis e implicações para a exploração

- **Contraste e toque.** WCAG 2.2 estabelece 4,5:1 para texto normal e, com exceções, 3:1 para informação visual necessária à identificação de componentes. O critério web 2.5.8 usa 24 × 24 CSS px com exceções. Para o protótipo Android, o alvo de 48 dp vem das diretrizes Android. A medida de linha é uma hipótese editorial a conferir com texto real. [W3C, recomendação de 2024](https://www.w3.org/TR/WCAG22/) · [Android Developers, acessibilidade no Compose](https://developer.android.com/develop/ui/compose/accessibility/api-defaults)
- **Figura e fundo.** Contornos e agrupamento ajudam a atribuir elementos a planos. A aplicação ao Nous é uma hipótese de projeto: testar um modal sobre a mesma biblioteca com scrim, superfície opaca e borda visível. [Wagemans e colaboradores, 2012](https://pubmed.ncbi.nlm.nih.gov/22845751/)
- **Superfícies e escalas.** Atlassian descreve elevação por superfícies semânticas. Radix documenta papéis de uso para cada passo e ressalva exceções. Na exploração, comparar os pares efetivos de cor vale mais que herdar uma escala inteira. [Atlassian Design System](https://atlassian.design/foundations/elevation) · [Radix Colors](https://www.radix-ui.com/colors/docs/palette-composition/understanding-the-scale)
- **Ordem de leitura e densidade.** A revisão da Linear descreve uma revisão conjunta de contraste, alinhamento e hierarquia. Para Acervo, o princípio se traduz em uma coluna estável de tempos e planos por luminância. Os valores exatos citados na biblioteca de referências são exemplos de leitura visual, sem compromisso de equivalência com tokens oficiais. [Equipe Linear, março de 2024](https://linear.app/now/how-we-redesigned-the-linear-ui)
- **Linguagens de plataforma.** Apple descreve o vidro como camada de controles. O Google apresenta a expressividade como um conjunto de escolhas de forma, cor, movimento e contenção. A inferência para o Nous é reservar separação espacial para ações e testar expressão pela geometria, inclusive em superfícies totalmente opacas. [Apple, visão geral do Liquid Glass](https://developer.apple.com/documentation/technologyoverviews/liquid-glass) · [Material Design, Material 3 Expressive](https://m3.material.io/blog/building-with-m3-expressive)
