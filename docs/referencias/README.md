# Referências da transferência

O [handoff do projeto novo](../HANDOFF.md) define a entrega. O [Design.md](../../Design.md) descreve os fundamentos visuais e os componentes. O código-fonte de origem em `be60a63c02a41c203dfbe71cbfd32c662353320f` define os valores e o comportamento usados como base. A pesquisa histórica explica as decisões anteriores. Em caso de divergência, use o código e os previews aprovados.

## Documentos copiados

- [README do módulo original](README-MODULO-ORIGINAL.md) — exemplo de consumo das quatro famílias e tema. As instruções Gradle se referem ao módulo dentro do repositório de origem.
- [Handoff da integração original](HANDOFF-INTEGRACAO-ORIGINAL.md) — registra a transição que criou `:designsystem` dentro do NOUSReadItLater. Os arquivos, estados e comandos descritos ali são históricos.
- [Análise de produto](01-product-analysis.md) — contexto de leitura, composição e auditoria anterior. O apontamento para a captura histórica preserva o nome do arquivo original, mantido no repositório de origem.
- [Pesquisa de design](02-design-research.md) — fundamentação de linguagem visual, contraste e ergonomia.
- [Biblioteca de referências](03-reference-library.md) — exemplos que informaram a pesquisa.
- [Pesquisa técnica](04-technical-research.md) — avaliação de materiais, cores e técnicas de desenho. O novo módulo reaproveita o contrato do menu e dos tokens aprovados.

## PNGs da origem

As imagens vieram da renderização real de Compose pela Android CLI na integração original. Os checksums das cópias conferiram com os arquivos produzidos pelo renderer. Os nove previews em comum com a linha de base aprovada foram comparados pixel a pixel. Os dois casos expandidos tiveram inspeção visual própria.

| Preview | Evidência disponível |
| --- | --- |
| [Biblioteca](previews/MainActivityPreview_0.png) | Cabeçalho, controles de filtro e ordenação, cartões e barra |
| [Leitor editorial](previews/ArticleReaderEditorialPreview_0.png) | Tela de leitura e hierarquia de conteúdo |
| [Tipografia do leitor](previews/ReaderTypographyOptionsPreview_0.png) | Controles, seleção e variantes de opções |
| [Ajustes e Glasmio](previews/SettingsGlasmioPreview_0.png) | Cards, opções de tema e presets |
| [Ajustes sem transparência no claro](previews/SettingsReduceTransparencyLightPreview_0.png) | Aparência da preferência ativa no claro |
| [Ajustes sem transparência no escuro](previews/SettingsReduceTransparencyDarkPreview_0.png) | Aparência da preferência ativa no escuro |
| [Adicionar link no claro](previews/ManualLinkSheetLightPreview_0.png) | Fluxo de entrada e botão primário |
| [Adicionar link no escuro](previews/ManualLinkSheetDarkPreview_0.png) | Fluxo de entrada, erro e botão primário |
| [Tentar novamente](previews/ShareOverlayRetryPreview_0.png) | Diálogo de erro e ação primária |
| [Menu expandido translúcido](previews/NousExpandedGlassMenuPreview_0.png) | Popup de ordenação aberto em claro |
| [Menu expandido opaco](previews/NousExpandedOpaqueMenuPreview_0.png) | Popup de ordenação aberto em escuro, com redução de transparência |

Esses arquivos são referências de renderização. Para o catálogo do projeto novo, gere previews equivalentes com seus próprios fixtures e identifique cada cenário. Verifique a procedência de imagens e material de demonstração antes de incluí-los nos commits do novo repositório.
