> **Registro histórico da biblioteca legada.** Não executar como plano de migração vigente; consulte o AGENTS.md e o Design System oficial.

# Prompt — Agente do NOUSReadItLater: consumir Glimismo via biblioteca :designsystem

## Objetivo

O agente responsável pelo aplicativo NOUSReadItLater deve alterar o consumo do motor Glimismo: em vez de manter uma dependência direta e própria do Glimismo no app, deverá consumi-lo **transitivamente** através da biblioteca `:designsystem` do repositório `NOUS-Components`.

## Contexto

- Biblioteca: `felipeolimadev/NOUS-Components`, branch `main`, repositório privado.
- Módulo `:designsystem` agora depende do Glimismo (decisão formalizada em `docs/DECISAO-GLASMIO-BIBLIOTECA.md`).
- O consumidor não deve mais adicionar o Glimismo como dependência direta separada.
- O Glimismo chega ao app transitivamente via `implementation(project(":designsystem"))`.

## Passos para o agente do NOUSReadItLater

### 1. Remover dependência direta do Glimismo

No `build.gradle.kts` do módulo do app (ou módulo de design) do NOUSReadItLater, remova qualquer declaração direta de dependência do Glimismo (ex: `implementation("...glasmio...")`).

### 2. Manter dependência do :designsystem

Mantenha/adicionar:

```kotlin
dependencies {
    implementation(project(":designsystem"))
    // O Glimismo vem transitivamente via :designsystem
}
```

### 3. Atualizar imports no código-fonte

Se o código do NOUSReadItLater importar classes do Glimismo diretamente, mantenha os imports (elas estarão disponíveis transitivamente), mas não declare a dependência no Gradle. Não altere o uso das APIs do Glimismo no código do app, a menos que seja necessário por mudança de versão.

### 4. Ajustar configuração de tema (se aplicável)

Se o NOUSReadItLater configurava o Glimismo independentemente (tema, cores, materiais), revise se essas configurações devem ser movidas para a biblioteca `:designsystem` ou mantidas no consumidor. De acordo com o contrato:

> *"A preferência, sua persistência e a configuração do motor Glasmio permanecem em quem consome a biblioteca."*

Portanto, a configuração do motor Glimismo (preferências, persistência, motor) continua no consumidor.

### 5. Validar o build

- Execute Gradle Sync no NOUSReadItLater.
- Compile o app (`./gradlew assembleDebug` ou equivalente).
- Verifique que não há erros de resolução de dependência relacionados ao Glimismo.
- Renderize previews que utilizem componentes ópticos (ex: `NousToolbarActionGroup`, se já consumido).

### 6. Commit e push

- Faça commit no repositório próprio do NOUSReadItLater.
- Envie ao remoto próprio.
- Não altere a visibilidade do GitHub nem faça push forçado.

## Escopo fora desta tarefa

- Não implementar o `NousToolbarActionGroup` no NOUSReadItLater nesta tarefa (a menos que solicitado separadamente).
- Não alterar componentes internos do NOUSReadItLater que não estejam relacionados ao Glimismo.
- Não publicar release ou Maven.

## Referências

- `docs/DECISAO-GLASMIO-BIBLIOTECA.md` (no repositório NOUS-Components)
- `docs/HANDOFF.md` (no repositório NOUS-Components)
- `docs/MIGRACAO-CONSUMIDOR.md` (no repositório NOUS-Components)
- Repositório privado: `https://github.com/felipeolimadev/NOUS-Components`

## Entregáveis esperados

1. Dependência direta do Glimismo removida do NOUSReadItLater.
2. Dependência `:designsystem` mantida/adicionada.
3. Build do NOUSReadItLater compilando com sucesso.
4. Commit e push no remoto próprio do NOUSReadItLater.
5. SHA do commit publicado reportado.

Inicie a implementação agora.
