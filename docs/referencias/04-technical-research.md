# 04 — Pesquisa Técnica: Gráficos, Shaders e Viabilidade em Jetpack Compose

> **Data:** 2026-12-03  
> **Ambiente-alvo:** Android (`minSdk = 29`, `targetSdk = 36`, `compileSdk = 37`), Jetpack Compose (`composeBom = 2026.09.00`).

---

## 1. Avaliação das Tecnologias Gráficas no Android / Compose

| Tecnologia | Requisito de API | Papel e Capacidade | Custo / Risco de Desempenho | Veredito para o NDS |
| :--- | :--- | :--- | :--- | :--- |
| **`GraphicsLayer` (`Modifier.graphicsLayer { }`)** | API 21+ (Compose nativo) | Isola transformações (alpha, scale, translation, clip, shadow, RenderEffect) na **Draw Phase**, evitando recomposição. | Baixíssimo quando usado com lambda; evita alocação de layers se reutilizado via `rememberGraphicsLayer()`. | **Obrigatório** como base de toda animação e camada do NDS. |
| **`RenderEffect.createBlurEffect` / `Modifier.blur`** | API 31+ (Android 12) | Blur gaussiano acelerado por GPU em um `RenderNode`. `Modifier.blur` borra o *próprio* conteúdo; backdrop blur exige captura do fundo. | Moderado a alto se aplicado em áreas grandes ou com raio animado a cada frame. | Usar com parcimônia e apenas com raio fixo ou downscaling; **proibido** em cards de lista. |
| **AGSL + `RuntimeShader`** | **API 33+ (Android 13)** | Shaders de fragmento por pixel: refração por SDF, aberração cromática, grain/dithering de papel, gradientes dinâmicos. | Alto em telas QHD+ se houver loops multi-tap ou branching; exige atualização de uniforms fora da recomposição (`withFrameNanos` / `graphicsLayer`). | Excelente para **micro-textura (grain sutil)** ou **lente óptica isolada** em API 33+, **sempre** com fallback limpo para API 29–32. |
| **SDF & Superelipses (`Continuous Corners`)** | API 21+ (via `Path` / `androidx.graphics.shapes`) ou API 33+ (SDF em AGSL) | Cantos com continuidade $G^2$ (transição suave de curvatura entre reta e arco), muito mais orgânicos que `RoundedCornerShape` circular. | `Path` cacheado em `Shape` tem custo próximo de zero após criação. `androidx.graphics.shapes` suporta morphing nativo. | **Alto potencial de assinatura visual:** implementar `NousSquircleShape` / `ContinuousRoundedShape` nativo em Compose sem depender de API 33+. |
| **Animações baseadas em Física (`spring`)** | API 21+ (Compose Animation) | Interrupção e reversão natural de gestos; controle via `stiffness` e `dampingRatio`. | Baixo; zero recomposição se conectado a `graphicsLayer` / `Animatable`. | **Padrão do NDS** para todo motion (com suporte a `LocalReduceMotion` → `snap()`). |

---

## 2. Comparativo de Bibliotecas de Backdrop Blur / Glass no Compose

| Biblioteca | Licença / Manutenção | Abordagem | Prós | Contras / Riscos para o NDS |
| :--- | :--- | :--- | :--- | :--- |
| **`Glasmio` (`io.github.neoruaa.glasmio:glasmio-ui:0.1.4`)** *(atual no projeto)* | Open source (GitHub `NEORUAA/Glasmio`), versão inicial `0.1.4` | Framework opinativo que replica iOS Liquid Glass (`GlasmioBackdrop`, `GlassSurface`, presets de navegação). | Já integrado no projeto; faz amostragem de backdrop + refração. | **Alto acoplamento estético ao iOS**; versão `0.1.4` jovem; obriga `GlasmioBackdrop` envolvendo toda a árvore; apresentou colisão visual com texto na captura real (`device-library.png`). |
| **`Haze` (`dev.chrisbanes.haze`)** | Apache 2.0, mantida por Chris Banes (padrão de mercado KMP/Compose) | Modifiers desacoplados (`hazeSource` + `hazeEffect`), suporte a blur progressivo, tint, noise e fallback automático pré-API 31. | Madura, performática, KMP-ready, não impõe estética Apple; suporta noise/grain e progressive blur. | Foco em blur/frost; não inclui refração líquida pesada (o que pode ser uma *vantagem* para evitar o look iOS). |
| **`Backdrop` (`io.github.kyant0:backdrop`)** | Apache 2.0 (`Kyant0/AndroidLiquidGlass`) | Primitivas AGSL de baixo nível para refração e vidro em Compose. | Controle fino de parâmetros ópticos sem impor componentes iOS. | Complexidade maior de shaders; requer API 33+ para efeitos completos. |

### Conclusão técnica sobre bibliotecas
- O NDS **não deve depender da estética opinativa do `Glasmio`** em seu núcleo (`Design System Core`).
- Caso a direção escolhida utilize superfícies translúcidas/ópticas, a arquitetura recomendada é um **contrato de material proprietário** (`NousMaterial` / `SurfaceMaterial`) que permita renderização em 3 níveis:
  1. **Óptico / Translúcido** (via `Haze` ou `RenderEffect`/AGSL isolado em API 31/33+);
  2. **Tátil Fosco** (superfície opaca com gradiente/borda hairline + opcional micro-grain);
  3. **Fallback / Reduzir Transparência** (100% opaco, alto contraste garantido, API 29+).

---

## 3. Espaço Perceptual de Cor (OKLCH / HCT) e Tokens

- **Problema atual:** `Color.kt` usa valores hex sRGB isolados sem relação matemática de luminância percebida.
- **Solução recomendada:** Definir as paletas do NDS usando **OKLCH** (ou HCT da biblioteca `material-color-utilities` já acessível ou via geração estática em tokens Kotlin + JSON DTCG). Isso garante que, mesmo quando outro aplicativo adotar o NDS e trocar a cor de destaque, os degraus tonais e as taxas de contraste WCAG (`4.5:1` / `3:1`) permaneçam matematicamente consistentes entre tema claro e escuro.

---

## 4. Orçamento de Desempenho Preliminar

- **Frame budget:** $\le 8.3\text{ms}$ em telas 120Hz ($\le 16.6\text{ms}$ em 60Hz).
- **Regra de ouro:** Nenhuma superfície com `RenderEffect` ou `RuntimeShader` pode ser aplicada dentro de itens roláveis (`LazyColumn` items). Superfícies ópticas (se existirem) ficam restritas a **no máximo 1–2 elementos flutuantes estacionários** (ex.: dock ou barra de leitura) e são desativadas automaticamente quando `LocalReduceTransparency.current == true`, em economia de bateria ou abaixo da API 31.

## 5. Validação das hipóteses técnicas para o Checkpoint 1

- As pranchas foram desenhadas com camadas opacas e primitivas Compose. Seus controles visuais dispensam dependências novas, shader e captura de backdrop. O orçamento em milissegundos continua sendo uma meta sem medição em aparelho.
- `RenderEffect` atua sobre o conteúdo do `RenderNode` e exige API 31 para blur. `RuntimeShader` é uma opção a partir da API 33. Para avaliar uma faixa óptica, medir primeiro o custo de capturar a fonte e redesenhar uma única camada sobre rolagem. Testar ruído, dispersão, borda e intensidade de modo independente. [Android Developers, RenderEffect](https://developer.android.com/reference/android/graphics/RenderEffect) · [Android Developers, AGSL](https://developer.android.com/develop/ui/views/graphics/agsl)
- O Haze 2 documenta módulos separados para blur e vidro refrativo e está identificado como beta no repositório consultado. A linha anterior e o Backdrop devem ser avaliados por versão antes de qualquer adoção. [Haze](https://github.com/chrisbanes/haze) · [AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass)
- Uma escala perceptual ajuda a ordenar tons. A taxa WCAG depende da luminância relativa das cores sRGB finais, incluindo gamut mapping e composição com o fundo. Recalcular os pares sempre que a cor de marca ou a opacidade mudar. [CSS Color 4, Oklab e Oklch](https://www.w3.org/TR/css-color-4/#ok-lab) · [W3C, WCAG 2.2](https://www.w3.org/TR/WCAG22/)
