# Referência de API

O pacote público é `com.felipeserver.nous.designsystem`.

`NousTheme(darkTheme, content)` instala `MaterialTheme`, `NousColors` e a tipografia editorial. `LocalReduceTransparency` é um `CompositionLocal<Boolean>` separado; quando verdadeiro, o menu usa o token opaco.

As quatro famílias são `NousDropdownMenu`, `NousOptionSurface`, `NousCard` e `NousPrimaryButton`. Os slots permanecem sob responsabilidade do consumidor. A opção acrescenta semântica `selected`; o botão encaminha `onClick`, `enabled`, `modifier` e o slot `RowScope` à primitiva Material 3.

Ao ampliar a biblioteca, preserve o namespace, adicione o componente em `:designsystem`, um fixture independente em `:sample`, documentação dos tokens e casos claro/escuro, selecionado/repouso, fonte ampliada e redução de transparência quando aplicável. Revalide após mudanças na BOM ou no Material 3.
