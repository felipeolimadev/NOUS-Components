# NOUS Components

Biblioteca independente de componentes Jetpack Compose extraída fielmente do `designsystem` do NOUSReadItLater no SHA `be60a63c02a41c203dfbe71cbfd32c662353320f`.

## Módulos

- `:designsystem`: API pública `com.felipeserver.nous.designsystem`.
- `:sample`: app independente que usa somente a API pública e demonstra tema, menu, opção, card e botão.

## Uso

```kotlin
NousTheme { NousPrimaryButton(onClick = save) { Text("Salvar") } }
```

Para o menu, mantenha o acionador e `NousDropdownMenu` no mesmo contêiner de ancoragem e forneça `LocalReduceTransparency` pelo estado do app. O consumidor controla expansão, seleção, rótulos, dimensões dos slots, navegação e persistência.

Consulte [Design.md](Design.md), [handoff](docs/HANDOFF.md) e [referência da API](docs/API.md). A validação visual deve usar os previews reais do `:sample`; builds Gradle completos são executados na VM Android.
