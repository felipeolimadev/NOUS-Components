> **Registro histórico da biblioteca legada.** Não executar como plano de migração vigente; consulte o AGENTS.md e o Design System oficial.

# Evidências de validação

## Código e Git

- Repositório: `https://github.com/felipeolimadev/NOUS-Components`, privado, branch `main`.
- Rodada 1: `9c6c05d` — projeto, módulos, referências e documentação-base.
- Rodada 2: `16e1d35` — wrapper Gradle reproduzível.
- Rodada 2 (correção): `6190685` — sample compilável com a API pública.
- SHA de origem portado: `be60a63c02a41c203dfbe71cbfd32c662353320f` (`NOUSReadItLater/designsystem`).

## Build integral

Executado no clone próprio da VM `android-vm`, após `source ~/.bashrc`, com `git rev-parse HEAD = 61906857519e930644e9823d95741e13e6f8a651`:

```text
bash ./gradlew --no-daemon assembleDebug
BUILD SUCCESSFUL in 1m 15s
65 actionable tasks: 65 executed
```

Artefatos verificados na VM:

- `designsystem/build/outputs/aar/designsystem-debug.aar` — SHA-256 `2cfbee56d7b8c4dfc736fbc8c703614bdc63d6f5cbfabf7049bf6457ef2d10ed`.
- `sample/build/outputs/apk/debug/sample-debug.apk` — SHA-256 `895e81523ef3fd93fa7bdf8af52f6b4d749205690dc0a97890796a175a651b02`.
- `adb devices` não listou dispositivos; instalação e interação em aparelho não foram realizadas.

## Visual

As referências PNG de menu claro translúcido e escuro opaco foram inspecionadas visualmente em `docs/referencias/previews/`. Elas confirmam cantos de 16 dp, contorno claro, hierarquia de duas opções e a troca de superfície transparente por superfície opaca no tema escuro.

O MCP Compose Preview registrou o projeto, mas não conseguiu preparar o módulo: `./gradlew composePreviewDiscover composePreviewDaemonStart` falhou no launcher Windows com “não é reconhecido como um programa operável”. Não foi fabricada uma imagem substituta; a limitação fica separada da inspeção das referências e do build real da VM. Os `@Preview` do sample permanecem declarados em `MainActivity.kt` para execução posterior quando o launcher local estiver corrigido.
