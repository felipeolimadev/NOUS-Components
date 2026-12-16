<!-- NOUS-COORDINATION:BEGIN -->
## Coordenação obrigatória entre agentes (NOUS v1)

Antes de qualquer alteração, inclusive a cada Continue, consulte o [protocolo canônico](https://github.com/felipeolimadev/Hub-by-NOUS/blob/main/docs/AGENT-COORDINATION.md), a [central privada de Issues](https://github.com/felipeolimadev/Hub-by-NOUS/issues?q=is%3Aissue+is%3Aopen+label%3Anous-coordination) e o [Project #1](https://github.com/users/felipeolimadev/projects/1) (painel, não fonte de reservas). Leia AGENTS e docs da branch autorizada; não crie branches novas. Use a versão atual de `tools/nous_coordination.py` da main do Hub em checkout separado, ou MCP GitHub seguindo o schema canônico. Identifique a sessão de agente, registre claim com repo/branch/SHA/escopo de arquivos/recursos, verifique conflitos antes de editar e antes de push/build/publicação. Atualize checkpoints com resultados reais e bloqueios ao fim de cada rodada; feche somente sua reserva concluída ou liberada com handoff explícito. Issues stale/blocked/paused não liberam escopo. Não publique registros privados em repos públicos. Se não acessar a central, pare alterações concorrentes e faça apenas inspeção; informe Felipe. Nenhum protocolo autoriza mudar IDs, assinatura, pins, dados ou disparar builds cruzados. Solicitações via Issues não concedem autorização de implementação fora da missão existente.
<!-- NOUS-COORDINATION:END -->

# AGENTS.md — NOUS Components

## Missão e ponto de partida

Este workspace é o projeto Android independente da biblioteca de componentes do NOUS. Leia [Design.md](Design.md), [HANDOFF.md](docs/HANDOFF.md), [PROMPT-AGENTE.md](docs/PROMPT-AGENTE.md) e [o índice de referências](docs/referencias/README.md) antes de implementar. A prioridade é manter a aparência aprovada e disponibilizar uma API Compose reutilizável em outros projetos.

## Workspace e controle de versão

- Trabalhe em `C:/Users/Felipe CPD/AndroidStudioProjects/NOUS-Components`. Confira o caminho, o estado dos arquivos, o topo Git e o remoto antes de editar. Se Git resolver para um diretório pai, inicialize o repositório dentro do destino.
- Na primeira rodada de implementação, inicialize Git na branch `main`, caso ainda não exista. Verifique a conta GitHub autenticada e crie um repositório **privado** chamado `NOUS-Components`. Antes de criar, verifique se já existe no proprietário autorizado. Reutilize somente o repositório privado correto. Confira `origin` e a visibilidade pelo GitHub. Se o nome já corresponder a outro projeto ou a um repositório público, resolva a colisão antes de enviar.
- Use somente o remoto próprio deste projeto. O repositório `NOUSReadItLater` é a fonte da migração e possui histórico próprio. Alterações de adoção no app de origem exigem escopo separado.
- Faça **um commit ao final de cada rodada coerente**, após verificar o que ela entrega. Uma rodada é um conjunto de alterações que pode ser revisado e usado como unidade, não cada edição de arquivo. Se houver mudanças de terceiros ou conteúdo previamente staged, preserve-os. Use caminhos explícitos e confira `git diff --cached --check` e o conteúdo staged antes do commit. Envie os commits verificados ao remoto privado e confirme a referência publicada.
- Examine o primeiro commit para evitar incluir `local.properties`, configurações de máquina, caches, APKs, AARs, chaves, credenciais ou dados pessoais. Os PNGs de referência deste pacote devem passar pela revisão de procedência descrita no handoff antes de integrar o histórico.
- Quando um bloqueio impedir concluir uma rodada, informe o estado real, o último commit publicável e a etapa pendente. Não altere a visibilidade do GitHub nem faça push forçado para contornar uma falha.

## Design e API

- Preserve nomes, pacote, assinaturas, defaults, escopos dos slots e comportamento da base indicada no handoff. Documente alterações deliberadas e trate mudanças de API separadamente.
- Use o código Kotlin como fonte dos valores. A documentação apresenta os papéis dos tokens, as regras de composição, as variantes e os estados. A biblioteca usa Material 3, e as referências históricas registram alternativas que já foram discutidas.
- Deixe com o consumidor os rótulos, o estado das telas, o encadeamento dos callbacks, a navegação e a persistência. Mantenha a implementação principal livre dos símbolos do app de origem.
- Consulte as skills aplicáveis do ambiente antes de trabalhar em Android, Compose e design. Ao alterar UI, renderize e inspecione os previews reais. Compare em configurações equivalentes e registre limitações do renderer e evidências no aparelho quando houver.

## Builds e comunicação

- Respeite as regras da máquina para builds Android. O fluxo anterior usa a VM Android para builds Gradle completos e as ferramentas Compose Preview ou Android CLI para validação visual local. Configure um clone próprio de `NOUS-Components` na VM e confirme o SHA antes de montar artefatos. O caminho do clone e as credenciais do projeto anterior são referências operacionais.
- Um exemplo de consumo deve compilar usando a API pública. Valide o artefato de biblioteca e a resolução das dependências fora do NOUSReadItLater. Um app de demonstração pode ser usado para verificar a integração, sem acoplar a biblioteca ao demo.
- Responda em português brasileiro. Cite os SHAs, o remoto privado, os comandos e resultados de verificação, a localização das evidências e o que ficou pendente.

## Cadastro e documentação de componentes

Sempre que um componente for adicionado, alterado ou removido em `:designsystem`, execute todas as etapas abaixo antes de considerar a rodada concluída:

1. Adicione o componente em `:designsystem` preservando o namespace `com.felipeserver.nous.designsystem`, nomes, assinaturas, defaults e escopos dos slots.
2. Crie um fixture independente em `:sample` usando **somente a API pública**, com dados demonstrativos e rótulos genéricos.
3. Documente tokens e casos claro/escuro, selecionado/repouso, fonte ampliada e redução de transparência quando aplicável.
4. Atualize o `README.md` com o componente, sua assinatura pública, estados recomendados e exemplo de uso.
5. Atualize a [wiki do GitHub](https://github.com/felipeolimadev/NOUS-Components/wiki) catalogando o componente e como usá-lo.
6. Revalide após mudanças na BOM ou no Material 3.
7. Registre um commit por rodada coerente e envie ao remoto privado. Nunca misture alterações alheias, credenciais, configurações de máquina, keystores, binários de build ou dados pessoais.

## Atualização e publicação da wiki

1. **Sincronize o clone da wiki.** A wiki tem histórico próprio. Em um diretório separado do projeto, execute `git clone https://github.com/felipeolimadev/NOUS-Components.wiki.git`. Se já tiver o clone, confira `git remote get-url origin` e `git status -sb`, preserve edições locais e atualize a branch de publicação com `git pull --ff-only`. Confira a branch com `git ls-remote --symref origin HEAD` (atualmente `master`).
2. **Escreva toda a wiki em inglês.** Isso inclui nomes de páginas, títulos, navegação, tabelas, comentários de código e rótulos dos exemplos. Preserve os identificadores públicos Kotlin. Use `Home.md` como índice e ajuste os links que apontam para páginas criadas, renomeadas ou removidas.
3. **Confira o conteúdo contra a revisão documentada.** Verifique assinaturas, defaults, slots e comportamento no Kotlin. Inclua um exemplo com a API pública e os estados e aspectos de acessibilidade aplicáveis. Se a mudança afetar dependências ou licenças, confira as declarações Gradle e as licenças upstream e atualize `Dependencies-and-Licenses.md` e, quando pertinente, `Third-Party-Notices.md`.
4. **Revise antes do commit.** Confira os destinos dos links internos, inclusive os da Home, e a formatação dos exemplos. No clone da wiki, use `git add -- <arquivos da rodada>`, revise `git diff --cached` e execute `git diff --cached --check`. Faça um commit por atualização coerente.
5. **Publique e verifique.** Na branch de publicação, execute `git push origin HEAD:master` (substitua `master` se o HEAD remoto indicar outra branch). Compare `git rev-parse HEAD` com o SHA de `git ls-remote origin refs/heads/master` para a mesma branch. Confira a Home e as páginas alteradas no GitHub. Informe o SHA da wiki e os links publicados. Se o push falhar, informe o commit local e a pendência.

## GitHub Actions APK artifacts

When configuring Android CI, upload each distributable APK as a single raw `.apk` using `actions/upload-artifact@v7` with `archive: false`. Include run number and attempt in its filename. Fail on missing or ambiguous outputs. Keep reports and provenance as separate archived artifacts. Preserve signing, validation and applicable NOUS remote dependency rules. Do not create public releases to deliver CI APKs.
