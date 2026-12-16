> **Registro histórico da biblioteca legada.** Não executar como plano de migração vigente; consulte o AGENTS.md e o Design System oficial.

# Prompt executável — NOUS-COMPONENTS-001

Copie o bloco abaixo para o agente responsável pela implementação. Os documentos que ele referencia já estão no workspace de destino.

---

## Contrato de delegação

### Agente e missão

Você é o agente Android e Jetpack Compose responsável por entregar o **NOUS Components**, uma biblioteca independente extraída do visual aprovado do aplicativo NOUSReadItLater. Execute a migração, a documentação e a verificação no workspace `C:/Users/Felipe CPD/AndroidStudioProjects/NOUS-Components`. Entregue um projeto que outro app Android Compose consiga consumir pela API pública e manter a partir da documentação.

### Leitura inicial obrigatória

1. No destino, leia `AGENTS.md`, [`Design.md`](../Design.md), `docs/HANDOFF.md` e `docs/referencias/README.md`. Use `Design.md` como especificação visual da migração. Ele descreve os tokens, a tipografia, a anatomia, os estados, a semântica e os casos de preview. Inspecione os PNGs relevantes antes de mudar código.
2. Na origem `C:/Users/Felipe CPD/AndroidStudioProjects/NOUSReadItLater`, leia o `AGENTS.md` aplicável e examine o módulo `designsystem/` **no SHA `be60a63c02a41c203dfbe71cbfd32c662353320f`**, enviado à branch `liquid-glass`. Leia também os chamadores e os previews que o handoff identifica. Confirme estado, branch, worktree, alterações staged, unstaged e arquivos não rastreados pertinentes antes de editar em qualquer workspace.
3. Identifique no código, para cada detalhe visual, se o valor vem do token, do wrapper, da primitiva Material 3 ou do consumidor. Use essa distinção na implementação e na documentação. A direção é a padronização aprovada, e os documentos de pesquisa são contexto histórico.

### Escopo e interfaces

- Crie um projeto Android Gradle independente com wrapper, catálogo de versões e módulo `:designsystem`. Conserve o pacote `com.felipeserver.nous.designsystem`. Use as versões da base registradas no handoff como ponto de partida, confira as versões efetivamente resolvidas e documente diferenças necessárias.
- Porte `NousDropdownMenu(expanded, onDismissRequest, content: @Composable ColumnScope.() -> Unit)`, `NousOptionSurface(selected, onClick, modifier, compact, content: @Composable () -> Unit)`, `NousCard(content: @Composable () -> Unit)` e `NousPrimaryButton(onClick, modifier, enabled, content: @Composable RowScope.() -> Unit)`. Leia as assinaturas exatas e os defaults no handoff e no Kotlin. Porte `NousTheme`, `NousColors` e `LocalReduceTransparency` com seus defaults e propagação.
- Preserve cores, tipografia, raio, contorno, sombra, opacidade de cada estado, semântica, dimensões ditadas pelos chamadores e encaminhamento de callbacks. Mantenha a composição Material usada pela origem. Confirme em especial a substituição de alpha do menu, a borda de 1,25 dp só na opção selecionada de tamanho padrão, o card de largura máxima e os defaults Material do botão desabilitado.
- Entregue um exemplo independente com as quatro famílias e imports públicos. Use previews próprios e, se necessário para provar consumo ou execução, um módulo `:sample` dependente da biblioteca. Use dados demonstrativos. Configure o exemplo de redução de transparência com estado do app consumidor.
- Mantenha `Design.md` como a referência visual do projeto e atualize-o conforme a implementação verificada. Complete os guias de instalação, integração, uso da API e extensão da biblioteca. Dê exemplos completos para novos consumidores, inclusive para conteúdos de slot com largura limitada e fonte maior. Indique quais padrões de composição o consumidor precisa implementar.

### Git e GitHub

- Inicialize **um novo repositório Git no diretório de destino** com `git init -b main` se ele ainda não tiver repositório próprio. Se já existir, inspecione e preserve o histórico. Configure `.gitignore` antes de stage, confira a identidade local e nunca reutilize o remoto da origem.
- Na primeira rodada, confirme a conta pelo GitHub CLI e crie **um repositório privado no GitHub chamado `NOUS-Components`** sob o proprietário autorizado, após verificar se já existe. `felipeolimadev` é a conta da origem. Use a conta autenticada apenas se corresponder ao proprietário autorizado. Um repositório próprio existente pode ser usado quando a identidade, a visibilidade e o histórico forem os esperados. Confira `origin`, URL e visibilidade privada antes do push. Se faltar autenticação ou houver uma colisão incompatível, preserve o trabalho local e informe o que impede criar ou usar o remoto.
- Faça **um commit ao final de cada rodada**, após verificar a unidade de trabalho e revisar os arquivos staged. Envie cada checkpoint concluído ao remoto privado. Use caminhos explícitos no stage, confira `git diff --cached --check` e valide os SHAs enviados. Nunca misture alterações alheias, credenciais, configurações de máquina, keystores, binários de build ou dados pessoais. Revise a procedência dos documentos e PNGs antes de versioná-los.
- Sugestão de rodadas. Primeiro, projeto e configuração independentes com validação do Gradle. Depois, componentes, tema e prova de consumo. Por fim, documentação, catálogo visual e evidências. Você pode ajustar a composição das rodadas ao que for tecnicamente verificável. Registre o commit ao fechar cada unidade coerente, em vez de commitar arquivo por arquivo ou concentrar tudo em um único commit final.

### Restrições

- A integração do NOUSReadItLater continua disponível como origem de referência. A migração do consumidor, a exclusão de código na origem, a cópia integral do app e a substituição da dependência original pertencem a um escopo separado. O projeto independente deve poder ser clonado e usado sem caminhos relativos para o workspace de origem.
- O projeto precisa apenas das quatro famílias e dos fundamentos de tema associados. Glasmio, preferências, banco de dados, captura de links, rótulos de produto e navegação ficam no consumidor. Mantenha o visual aprovado e a API da transferência. Publicação Maven, lançamento público, release assinada e redesign ficam fora desta execução.
- Siga as regras da máquina para builds. Use Compose Preview ou Android CLI para renderização local, e a VM Android para builds Gradle completos. Use um checkout próprio do novo repositório na VM, confira o SHA exato e preserve estados locais de outros clones. Use a resolução verificada de AGP sem depender de um plugin de aplicação invisível no classpath.

### Verificação e aceite

1. Confirme que a biblioteca resolve e compila a partir do repo privado novo, e que o exemplo compila com a API pública. Mostre a dependência do consumidor e a assinatura das APIs efetivamente utilizadas.
2. Renderize e inspecione os menus abertos em claro e escuro, com transparência padrão e reduzida, as opções compacta e padrão em repouso e selecionadas, o card com conteúdo realista e o botão habilitado, desabilitado e com conteúdo composto. Verifique semântica e bounds quando o renderer os exportar. Em especial, a Android CLI anterior exibiu o popup no PNG e omitiu seus nós na árvore. Observe as imagens.
3. Compare com as referências somente em condições equivalentes. Se as composições do novo catálogo forem diferentes, verifique diretamente os tokens e o comportamento e diga quais diferenças decorrem do contexto do exemplo. Use previews em que o fundo contrastante permita observar a opacidade. Exercite os cliques e os estados em aparelho/simulador quando disponível e explicite o alcance do teste.
4. Confira README, guias de design e API, integridade dos links, nomenclatura, passos de consumo, evidências, `git diff --check`, checkpoints publicados e visibilidade privada do repositório. Corrija inconsistências encontradas antes de fechar a rodada correspondente.

### Formato de retorno

Responda em português brasileiro com o caminho do projeto, o link para o GitHub privado e a branch, os commits por rodada, a estrutura dos módulos, a API preservada, o exemplo de adoção, os documentos gerados, os comandos executados e os resultados. Aponte fontes de evidência, limitações reais de renderer ou aparelho, escolhas de compatibilidade e pendências. Distinga o que foi comprovado no projeto novo do que já havia sido comprovado no NOUSReadItLater. Entregue código e artefatos de verificação utilizáveis, além do resumo.
