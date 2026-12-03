# 03 — Biblioteca de Referências (Produtos e Referências Não Digitais)

> **Data:** 2026-12-03  
> **Objetivo:** Analisar referências digitais e físicas para extrair princípios estruturais originais, evitando que o NDS se torne uma colagem de apps existentes.

---

## 1. Produtos Digitais e Aplicativos de Produtividade / Leitura

### 1.1 Linear
- **Princípio demonstrado:** Hierarquia por degraus de luminância no modo escuro (`#08090A` → `#0F1011` → `#141516`), bordas *hairline* (`rgba(255,255,255,0.05)`), micro-pesos tipográficos (ex.: `510`) e cor de acento usada apenas como sinal semântico.
- **Por que funciona:** Elimina sombras pesadas que sujam o dark mode e reduz ruído visual a zero.
- **Limitações:** Estética fria/técnica que pode parecer clínica para leitura literária/ensaios.
- **Reinterpretação no NDS:** Adotar a disciplina de **degraus de luminância + bordas hairline** para o tema escuro do Nous, mas substituindo o cinza frio por tons orgânicos quentes (oliva-carvão / pedra).

### 1.2 Things 3
- **Princípio demonstrado:** Tatilidade limpa (*"soft paper & ink"*), espaço em branco estrutural, transições espaciais contínuas onde o toque abre um cartão no próprio lugar.
- **Por que funciona:** Transmite calma e organização física sem cair em esqueumorfismo datado.
- **Limitações:** Visual fortemente atrelado a convenções iOS/macOS.
- **Reinterpretação no NDS:** Trazer a sensação de **cartão de papel físico bem cortado** e a clareza de estado concluído/não lido, com geometria própria Android/NDS.

### 1.3 Bear & Craft
- **Princípio demonstrado:** Tipografia Markdown impecável, conforto de leitura como prioridade absoluta, contraste suave entre papel e tinta.
- **Por que funciona:** Respeita a medida da linha, o ritmo de cabeçalhos e oculta o chrome durante a imersão.
- **Limitações:** Bear pode parecer monocromático demais; Craft às vezes abusa de cards decorativos.
- **Reinterpretação no NDS:** Tratar a coluna de leitura como um **objeto editorial sagrado**, com controles periféricos que recuam silenciosamente ao rolar.

### 1.4 Instapaper, Readwise Reader & Matter
- **Instapaper:** Referência em simplicidade tipográfica e leitura com uma mão; falha em modernidade visual.
- **Readwise Reader:** Referência em velocidade e poder para pesquisa; falha por sobrecarga cognitiva (chrome denso demais).
- **Matter:** Referência em polimento editorial contemporâneo e micro-interações; falha por exclusividade iOS e excesso de padding em telas menores.
- **Síntese para o NDS:** O Nous deve ocupar o ponto exato entre **a pureza de leitura do Instapaper** e **o polimento editorial contemporâneo do Matter**, sem a densidade opressiva do Readwise Reader.

### 1.5 Nothing OS & Arc / Raycast
- **Nothing OS:** Prova que um sistema Android pode ter **assinatura geométrica e tipográfica própria** reconhecível até em preto e branco, sem copiar Google nem Apple.
- **Arc & Raycast:** Demonstram rigor de grid, barras de comando rápidas e clareza instrumental.
- **Reinterpretação no NDS:** Buscar uma **assinatura estrutural reconhecível em escala de cinza** (proporção, traço, ritmo e comportamento), não dependente de blur ou cor.

---

## 2. Referências Fora do Universo Digital

| Referência | Princípio demonstrado | Aplicação e reinterpretação original no NDS |
| :--- | :--- | :--- |
| **Design Industrial — Dieter Rams / Braun** | *"Weniger, aber besser"* (Menos, porém melhor). Honestidade estrutural, alinhamento rigoroso, cor de acento única e funcional (detente mecânico). | **Controles como instrumentos precisos:** nada decorativo; botões e indicadores com resposta tátil clara (sem bounce lúdico); cor `Clay` reservada estritamente para foco ativo/alerta/progresso, `Olive` para ação primária. |
| **Tipografia Suíça & Design Editorial Impresso** (*Kinfolk*, *Apartamento*, *Monocle*) | Grid assimétrico rigoroso, contraste entre serifa editorial (títulos/ensaios) e grotesca limpa (metadados/UI), filetes divisores finos, rótulos em caixa alta com *tracking* aberto. | **Esqueleto informacional do Nous:** Seções mensais (`DEZEMBRO 2026`), metadados tabulares, hierarquia onde a tipografia organiza a tela antes mesmo de qualquer caixa ou borda. |
| **Arquitetura Minimalista** (Peter Zumthor, Tadao Ando) | Luz indireta, superfícies minerais/foscas, profundidade pela sobreposição de planos sólidos e frestas de luz, nunca por brilho excessivo. | **Profundidade arquitetônica:** Em vez de vidro brilhante por toda parte, usar planos de papel/pedra fosca com frestas luminosas sutis ou uma única lâmina translúcida calibrada apenas onde há movimento abaixo. |
| **Óptica & Papel Físico** (Lentes de precisão, papel algodão 120g) | Papel absorve luz (conforto ocular); vidro de precisão concentra luz apenas na borda chanfrada sem distorcer o centro de leitura. | **Separação de materiais:** Superfícies de leitura são sempre foscas/opacas (`Paper`/`Stone`); superfícies ópticas (se usadas) mantêm o centro nítido e reservam a refração/chanfro apenas para a moldura de controle. |

## 3. Referências de produto verificadas na retomada

- **Things, Bear e Craft.** As páginas permitem comparar lista de tarefas, edição Markdown e documentos compostos. A inferência para Margem é manter a estrutura de títulos e metadados reconhecível entre biblioteca e leitor. A aprovação depende de comparar conteúdo idêntico em densidades diferentes. [Cultured Code, Things](https://culturedcode.com/things/) · [Shiny Frog, Bear](https://bear.app/) · [Craft](https://www.craft.do/)
- **Readwise Reader e Raycast.** Reader documenta captura e organização de tipos variados de conteúdo. Raycast demonstra acesso rápido por uma superfície de comandos. Para Acervo, traduzir isso em campos previsíveis e navegação direta, preservando tempo e fonte na primeira leitura de cada linha. [Readwise Reader](https://readwise.io/read) · [Raycast](https://www.raycast.com/)
- **Arc e Notion.** Arc é uma referência histórica de organização do chrome. A página atual registra o encerramento do produto, por isso serve como evidência histórica. Notion oferece outra referência de como a estrutura do documento pode organizar a tela. A inferência para Limiar é dar uma borda clara a cada mudança de plano e limitar a quantidade de camadas simultâneas. [The Browser Company, despedida do Arc](https://arc.net/) · [Notion](https://www.notion.com/product)
