> **Registro histórico da biblioteca legada.** Não executar como plano de migração vigente; consulte o AGENTS.md e o Design System oficial.

# Prompt de migração — NOUSReadItLater passa a usar o módulo :designsystem externo

Este documento é o handoff para o agente responsável pelo NOUSReadItLater substituir a geração interna dos componentes (módulo `designsystem/` do app de origem) pelo consumo da biblioteca externa `NOUS-Components`.

## Contexto

- Biblioteca extraída: `felipeolimadev/NOUS-Components`, branch `main`, repositório privado.
- Pacote público: `com.felipeserver.nous.designsystem`.
- SHA de origem portado: `be60a63c02a41c203dfbe71cbfd32c662353320f` (NOUSReadItLater/designsystem).
- Módulo externo disponível: `:designsystem` (Android Library, Compose, Material 3).

## O que muda no NOUSReadItLater

### Antes (componentes internos)

O app mantém os componentes em `designsystem/` dentro do próprio repositório `NOUSReadItLater`, com símbolos como `NousTheme`, `NousDropdownMenu`, `NousOptionSurface`, `NousCard`, `NousPrimaryButton`, `NousColors` e `LocalReduceTransparency`.

### Depois (consumo do módulo externo)

O app deixa de gerar esses componentes internamente e passa a consumi-los como dependência de projeto do módulo `:designsystem` da biblioteca `NOUS-Components`.

## Passos para o agente do NOUSReadItLater

### 1. Adicionar o módulo local no settings.gradle.kts

```kotlin
// settings.gradle.kts (NOUSReadItLater)
include(":designsystem")
project(":designsystem").projectDir = file("../caminho/para/NOUS-Components/designsystem")
```

Ajuste o caminho relativo conforme a localização do clone de `NOUS-Components` no disco.

### 2. Declarar a dependência no módulo do app

No `build.gradle.kts` do módulo que consome os componentes (ex.: `:app` ou o módulo de design do NOUSReadItLater):

```kotlin
dependencies {
    implementation(project(":designsystem"))
}
```

O `:designsystem` já expõe via `api` a BOM do Compose, `androidx.compose.ui` e `androidx.compose.material3`, então essas dependências transitam automaticamente.

### 3. Remover os componentes internos

Remova do NOUSReadItLater os arquivos que agora vêm da biblioteca externa:

| Arquivo (origem) | Responsabilidade | Ação |
|------------------|------------------|------|
| `designsystem/src/main/java/com/felipeserver/nous/designsystem/NousTheme.kt` | Tema, MaterialTheme, tipografia | **Remover** |
| `designsystem/src/main/java/com/felipeserver/nous/designsystem/NousColors.kt` | Paletas de cor, `NousColors` | **Remover** |
| `designsystem/src/main/java/com/felipeserver/nous/designsystem/NousSurfaces.kt` | Menu, opção, card, `LocalReduceTransparency` | **Remover** |
| `designsystem/src/main/java/com/felipeserver/nous/designsystem/CaptureUiComponents.kt` | Botão primário | **Remover** |

Ajuste os caminhos conforme a estrutura real do NOUSReadItLater.

### 4. Atualizar imports no app

Substitua imports internos pelo pacote público da biblioteca:

```kotlin
// Antes (interno)
import com.felipeserver.nous_readitlater.designsystem.NousTheme
import com.felipeserver.nous_readitlater.designsystem.NousDropdownMenu
// ...

// Depois (externo)
import com.felipeserver.nous.designsystem.NousTheme
import com.felipeserver.nous.designsystem.NousDropdownMenu
// ...
```

### 5. Fornecer LocalReduceTransparency pelo estado do app

A biblioteca expõe `LocalReduceTransparency` como `CompositionLocal<Boolean>` (default `false`). O consumidor (NOUSReadItLater) continua responsável por:

- Ler a preferência do usuário (redução de transparência).
- Fornecer o valor acima do menu com `CompositionLocalProvider`.
- Persistir a preferência.
- Controlar `expanded`, `onDismissRequest`, seleção, rótulos, navegação e persistência.

Exemplo:

```kotlin
NousTheme(darkTheme = dark) {
    CompositionLocalProvider(LocalReduceTransparency provides reduzirTransparencia) {
        NousDropdownMenu(
            expanded = menuAberto,
            onDismissRequest = { menuAberto = false }
        ) {
            // itens do menu
        }
    }
}
```

### 6. Validar o consumo

- O módulo `:sample` de `NOUS-Components` já prova o consumo usando somente a API pública. Consulte `sample/src/main/java/com/felipeserver/nous/sample/MainActivity.kt` como referência de composição.
- Compile o NOUSReadItLater com o módulo local referenciado.
- Renderize os previews de menu (aberto claro/escuro, transparência padrão e reduzida), opção (padrão/compacta, selecionada/repouso), card (largura restrita e longa) e botão (habilitado/desabilitado, conteúdo composto).

### 7. Escopo fora desta migração

Conforme o handoff, estão fora do primeiro porte:
- Reestruturação do NOUSReadItLater.
- Motor Glasmio, persistência de preferências, captura de links, navegação.
- Redesign visual, novos esquemas, alterações que quebram API.
- Publicação de release ou Maven.

A substituição da dependência do NOUSReadItLater pela biblioteca externa fica para esta rodada com escopo próprio, depois de provar um modo de consumo estável.

## Contrato público a preservar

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
```

O namespace `com.felipeserver.nous.designsystem` deve ser mantido. Não altere assinaturas, defaults ou escopos de slot sem tratar como mudança de API separada.

## Referências

- [README principal](https://github.com/felipeolimadev/NOUS-Components/blob/main/README.md)
- [Design.md](https://github.com/felipeolimadev/NOUS-Components/blob/main/Design.md)
- [docs/API.md](https://github.com/felipeolimadev/NOUS-Components/blob/main/docs/API.md)
- [docs/HANDOFF.md](https://github.com/felipeolimadev/NOUS-Components/blob/main/docs/HANDOFF.md)
- [Wiki do GitHub](https://github.com/felipeolimadev/NOUS-Components/wiki)
