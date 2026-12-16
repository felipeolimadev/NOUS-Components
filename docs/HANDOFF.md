> **Registro histórico da biblioteca legada.** Não executar como plano de migração vigente; consulte o AGENTS.md e o Design System oficial.

# Handoff — NOUS Components

## Entrega e decisão de design

Crie um projeto Android independente em `C:/Users/Felipe CPD/AndroidStudioProjects/NOUS-Components` a partir do módulo Compose já implementado no NOUSReadItLater. O destino deve ser a fonte de manutenção da biblioteca extraída, com código, documentação e exemplo para adoção por outros projetos. A primeira versão deve reproduzir o visual aprovado no app, incluindo suas diferenças entre os temas claro e escuro e a opção de reduzir transparência.

O usuário aprovou a identidade visual da padronização e descartou o redesign anterior. As pesquisas copiadas explicam alternativas consideradas e o contexto do produto. Para valores, assinaturas e comportamento vigentes, use o Kotlin no SHA de referência e as imagens verificadas.

A etapa que gerou este pacote entregou documentação, referências e regras do novo workspace. A implementação, a inicialização Git e a criação do repositório remoto pertencem à rodada do próximo agente.

## Origem, destino e rastreabilidade

| Item | Referência |
| --- | --- |
| Origem local | `C:/Users/Felipe CPD/AndroidStudioProjects/NOUSReadItLater` |
| Repositório de origem | `felipeolimadev/NOUSReadItLater`, privado |
| Branch da integração | `liquid-glass` |
| SHA da transferência | `be60a63c02a41c203dfbe71cbfd32c662353320f` |
| Módulo de origem | `designsystem/` |
| Pacote público | `com.felipeserver.nous.designsystem` |
| Destino local | `C:/Users/Felipe CPD/AndroidStudioProjects/NOUS-Components` |
| GitHub novo | `NOUS-Components`, privado, sob a conta autorizada. Confirme o login. `felipeolimadev` é a conta da origem |

Leia o `AGENTS.md` do destino e as regras aplicáveis da origem. A origem tem arquivos locais fora do commit. Leia o módulo pelo SHA e verifique os arquivos de referência antes de copiar. Use `git show <sha>:<caminho>` ou um checkout isolado se o worktree de origem tiver seguido adiante. Preserve a integração do app existente. A substituição da dependência do NOUSReadItLater pela biblioteca externa fica para uma rodada com escopo próprio, depois de provar um modo de consumo estável.

### Mapa do código de referência

Os caminhos abaixo são relativos à origem.

| Arquivo | Responsabilidade |
| --- | --- |
| `designsystem/src/main/java/com/felipeserver/nous/designsystem/NousSurfaces.kt` | Menu, opção, card e `LocalReduceTransparency` |
| `designsystem/src/main/java/com/felipeserver/nous/designsystem/CaptureUiComponents.kt` | Botão primário e a configuração de cores |
| `designsystem/src/main/java/com/felipeserver/nous/designsystem/NousColors.kt` | Paletas clara e escura, provider e acesso público aos tokens |
| `designsystem/src/main/java/com/felipeserver/nous/designsystem/NousTheme.kt` | Mapeamento Material 3, fallback do sistema e tipografia |
| `designsystem/build.gradle.kts`, `designsystem/src/main/AndroidManifest.xml` | Configuração Android Library e dependências de API |
| `designsystem/README.md` | Exemplo de consumo usando as quatro famílias |
| `app/src/debug/java/com/felipeserver/nous_readitlater/DesignSystemMenuPreviews.kt` | Casos com popup expandido nas duas configurações de transparência |
| `app/src/main/java/com/felipeserver/nous_readitlater/MainActivity.kt` | Biblioteca, menus do leitor, opções e Ajustes. Use como referência de composição |
| `app/src/main/java/com/felipeserver/nous_readitlater/ManualLinkSheet.kt` e `ShareOverlayActivity.kt` | Casos do botão primário e integração com preferências do app |
| `app/src/main/java/com/felipeserver/nous_readitlater/ui/theme/Theme.kt` | Wrapper que encaminha o tema ao módulo |
| `gradle/libs.versions.toml`, `gradle/wrapper/gradle-wrapper.properties` | Versões reproduzíveis da base |

## Contratos públicos a preservar

```kotlin
@Composable
fun NousDropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    content: @Composable ColumnScope.() -> Unit,
)

@Composable
fun NousOptionSurface(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
    content: @Composable () -> Unit,
)

@Composable
fun NousCard(content: @Composable () -> Unit)

@Composable
fun NousPrimaryButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit,
)

@Composable
fun NousTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
)

val LocalReduceTransparency = staticCompositionLocalOf { false }
// NousColors é o objeto público com getters @Composable para a paleta ativa.
```

As regras de anatomia, tokens, dimensões, estados e semântica de cada componente estão no [Design.md](../Design.md), a referência visual da migração.

## Estrutura e compatibilidade do novo projeto

- Projeto Gradle Kotlin DSL com wrapper, catálogo de versões próprio e módulo `:designsystem` com Android Library e Compose. Use o namespace atual e mantenha a API Kotlin pública. A base registrada usa Gradle 9.6.0, AGP 9.4.1, Kotlin Compose 2.4.21, Compose BOM 2026.09.00, Material 3 1.5.0, `compileSdk = 37`, `minSdk = 29` e compatibilidade Java 11 no módulo. O JDK de build usado na VM é 17. Confirme a toolchain resolvida e documente divergências necessárias.
- A integração antiga resolve `com.android.library` a partir do classpath do plugin Android de aplicação na raiz. Num projeto de biblioteca independente, declare a versão ou a estratégia de resolução de AGP explicitamente. A tentativa anterior com marcador versionado de `com.android.library` falhou no ambiente Windows antes da correção. Se reaparecer, diagnostique marcador, repositórios e TLS. Mantenha a validação TLS ativa. A execução local anterior funcionou com um truststore temporário baseado nas raízes do Windows.
- A implementação usa Compose UI e Material 3 sob a BOM. Verifique, em compilação, que os tipos usados pelas assinaturas estão acessíveis ao consumidor. Exporte as dependências públicas necessárias. Use dependência de projeto em exemplo local e prove pelo menos um caminho de consumo independente do código do NOUSReadItLater. Se documentar AAR ou publicação futura, explique a resolução das dependências transitivas e os metadados necessários.
- Use previews próprios ou um módulo de exemplos pequeno quando necessário para validar a UI. Caso crie `:sample`, ele depende de `:designsystem` e importa somente sua API pública. O núcleo continua Android Library. Use dados demonstrativos e rótulos genéricos.

## Git, GitHub e rodadas

1. Confira o estado do destino. Inicialize Git com branch `main` se necessário. Faça o inventário do primeiro commit, crie o `.gitignore` e confira a ausência de artefatos privados, chaves e dados de máquina.
2. Confirme a conta autenticada com `gh auth status`. Verifique se o nome `NOUS-Components` já existe no proprietário autorizado e confirme que o remoto pretendido é privado. Crie o repositório **privado** na primeira rodada se estiver disponível. Confira o remoto `origin`, a identidade e `visibility == PRIVATE` com `gh repo view`.
3. Faça **um commit ao final de cada rodada** coerente. Verifique o conteúdo staged antes do commit e envie o checkpoint ao remoto privado. A sequência sugerida é base do projeto e dependências, portabilidade da API e dos componentes, depois documentação de uso e evidências. Ajuste a divisão ao andamento real, mantendo cada checkpoint revisável. Registre SHAs e escopo das rodadas.
4. Compilação na VM deve partir de um checkout próprio e do SHA publicado da rodada. Se houver mudanças na VM, preserve-as e use um worktree isolado. Registre o comando, o SHA e a saída que comprova o sucesso. Para o novo projeto, valide o AAR do módulo e, quando houver, a compilação do consumidor. Um APK só é necessário para validar um app de demonstração em execução.

## Linha de base e validação esperada

- A Android CLI compilou para preview após uma falha do MCP em uma função nativa do `RenderNode`. Na integração `be60a63`, os **nove previews comparáveis** tiveram as mesmas dimensões e pixels da padronização aprovada. A comparação comparável corresponde à biblioteca, leitor editorial, tipografia, Ajustes Glasmio, redução de transparência em claro e escuro, capturas manual clara e escura e diálogo de nova tentativa.
- Os dois previews direcionados exibiram, nos PNGs, os itens do menu aberto translúcido claro e opaco escuro. As árvores exportadas pela CLI omitiram os nós do popup nesses casos. Nos nove previews comparáveis, limites e valores semânticos foram preservados. Três relatórios mudaram a ordem textual de enumeração das ações.
- Na VM, o `assembleDebug` do NOUSReadItLater concluiu para `be60a63`. O aplicativo foi atualizado por `adb install -r` com assinatura compatível e data inicial de instalação preservada. Sem resultado conclusivo dos testes de interação interrompidos. Os PNGs de layoutlib e esse build dizem respeito à origem, não certificam o projeto novo.
- Use o índice de referências para as evidências copiadas. Os PNGs têm procedência da renderização original e mostram os contextos do app. Para validar o destino, gere imagens atuais com Compose Preview e compare cenários equivalentes quando possível. Se os novos previews usarem composições diferentes, compare tokens e contratos visuais e descreva a diferença de contexto. Comparação pixel a pixel só vale com a mesma composição, tema, dados, dimensões, densidade e configuração de render.

### Matriz mínima de aceite do destino

| Área | Validação |
| --- | --- |
| Projeto e dependências | Projeto abre nativamente, wrapper e módulos resolvem em checkout próprio e biblioteca compila sem módulo ou símbolos do app original |
| Portabilidade | Exemplo independente usa só imports públicos, compila e instancia as quatro famílias |
| Menu | Fechado e aberto, duas opções reais, tema claro e escuro, transparência padrão e reduzida, solicitação de fechamento encaminhada. Renderize as combinações relevantes |
| Opção | Padrão e compacta, ambas selecionadas e não selecionadas. Confira borda, altura escolhida pelo consumidor, rótulo e estado acessível |
| Card | Largura dentro de pai restrito, padding definido pelo consumidor e conteúdo que cresce sem cortes |
| Botão | Habilitado e desabilitado, slot com texto e composição com ícone/indicador, callback encaminhado somente quando habilitado |
| Tema | Paletas e tipografia documentadas na implementação efetiva, escala de fonte maior e leitura dos rótulos dos controles |
| Evidência | PNGs oriundos do renderer real, árvores quando disponíveis, limitações declaradas e distinção entre preview, compilação e interação em aparelho |
| Documentação | Guias de instalação, referência de API e tokens, estados, exemplos compiláveis, validação e instruções para estender com compatibilidade |
| GitHub | Remoto novo e privado, visibilidade verificada, um commit por rodada e SHAs publicados reportados |

## Documentação que o próximo agente deve concluir

Complete o README de entrada com pré-requisitos, instalação para outro projeto, configuração de tema e exemplos. Use o [Design.md](../Design.md) como referência de fundamentos e fichas dos componentes. Complete a referência de API com exemplos compiláveis e explique como verificar fidelidade após alterações na BOM ou no Material 3.

Registre nas fichas as questões de compatibilidade que importam para reutilização, como disponibilidade de APIs Android, tamanho de área clicável, texto ampliado, conteúdo fornecido pelos slots e alternativas que o consumidor pode implementar com a API existente. Descreva o procedimento para acrescentar um componente à biblioteca e à matriz de previews. O catálogo documentado deve corresponder à API e ao Gradle verificados.

## Limites desta transferência

Considere fora do primeiro porte a reestruturação do NOUSReadItLater, o motor Glasmio, a persistência de preferências, a navegação, o redesenho visual, a criação de esquemas novos, as alterações que quebram API e a publicação de release ou Maven. A criação do novo repositório privado e o push dos commits de desenvolvimento fazem parte da implementação. Valide a procedência das imagens e referências antes de versioná-las no remoto, mantendo apenas o que puder ser reutilizado e livre de conteúdo de aparelho ou dados de leitura pessoais.
