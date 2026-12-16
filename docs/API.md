> **Registro histórico da biblioteca legada.** Não executar como plano de migração vigente; consulte o AGENTS.md e o Design System oficial.

# Referência de API

O pacote público é `com.felipeserver.nous.designsystem`.

`NousTheme(darkTheme, content)` instala `MaterialTheme`, `NousColors` e a tipografia editorial. `LocalReduceTransparency` é um `CompositionLocal<Boolean>` separado; quando verdadeiro, o menu usa o token opaco.

As cinco famílias são `NousDropdownMenu`, `NousOptionSurface`, `NousCard`, `NousPrimaryButton` e `NousToolbarActionGroup`. Os slots permanecem sob responsabilidade do consumidor. A opção acrescenta semântica `selected`; o botão encaminha `onClick`, `enabled`, `modifier` e o slot `RowScope` à primitiva Material 3; o grupo de ações oferece uma cápsula de vidro com superfície óptica compartilhada.

## NousToolbarActionGroup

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

- Altura padrão: 44 dp. Área de toque por ação: mínimo 48×48 dp. Ícones: 20–22 dp.
- Formato: cápsula (canto = 22 dp).
- `selectedIndex` aplica destaque cromático (`NousColors.OliveSoft`).
- `enabled = false` desabilita todas as ações com opacidade reduzida.
- Engine óptico opcional via `LocalNousToolbarOpticalEngine` (fallback: `NousToolbarOpticalEngine.Fallback` com Material 3).

Ao ampliar a biblioteca, preserve o namespace, adicione o componente em `:designsystem`, um fixture independente em `:sample`, documentação dos tokens e casos claro/escuro, selecionado/repouso, fonte ampliada e redução de transparência quando aplicável. Revalide após mudanças na BOM ou no Material 3.
