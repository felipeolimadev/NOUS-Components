> **Registro histórico da biblioteca legada.** Não executar como plano de migração vigente; consulte o AGENTS.md e o Design System oficial.

# Decisão de arquitetura — Glimismo como dependência da biblioteca `:designsystem`

## Data

03/12/2026

## Decisão

A biblioteca `:designsystem` do NOUS-Components **passará a depender do motor Glimismo** como dependência de implementação (`implementation` ou `api`, conforme resolução de dependências transitivas), em vez de deixar o Glimismo exclusivo do consumidor NOUSReadItLater.

## Motivação

- O componente `NousToolbarActionGroup` (e futuros componentes de efeito óptico/Liquid Glass) requerem mecanismos de renderização compartilhada da Glimismo: backdrop sampling, refração óptica, difusão, matrizes de luminosidade, highlights dependentes da geometria, sombras nativas, adaptação de aparência, feedback luminoso localizado e animações de pressão/liberação.
- Fornecer esses efeitos diretamente na biblioteca, abstraídos por uma API pública genérica, evita que cada consumidor reimplemente a lógica óptica.
- A biblioteca continua genérica e independente de regras de negócio, navegação, ViewModels ou funcionalidades específicas de qualquer aplicativo consumidor.

## Impacto no escopo

| Item | Antes | Depois |
|------|-------|--------|
| Dependência do `:designsystem` | Material 3 + tokens próprios | Material 3 + tokens próprios + Glimismo |
| Consumidores da biblioteca | Precisam adicionar Glimismo separadamente | Recebem Glimismo transitivamente via `:designsystem` |
| NOUSReadItLater | Consome Glimismo própria | Consome Glimismo via biblioteca `:designsystem` |
| Outros projetos consumidores | Sem suporte a efeitos ópticos | Suporte a efeitos ópticos via `:designsystem` |

## Conformidade com o contrato original

Esta decisão altera uma restrição do contrato original ("Glasmio fica no consumidor"). A alteração é deliberada, documentada neste ADR e trata-se de uma mudança de escopo aprovada. Não é uma alteração que quebra API pública existente (`NousTheme`, `NousDropdownMenu`, `NousOptionSurface`, `NousCard`, `NousPrimaryButton`, `LocalReduceTransparency` permanecem inalteradas).

## Ações necessárias

1. **No repositório NOUS-Components:**
   - Adicionar o Glimismo como dependência no `designsystem/build.gradle.kts`.
   - Atualizar a implementação de `NousToolbarActionGroup` para utilizar os mecanismos ópticos da Glimismo quando disponível, com fallback coerente para dispositivos sem suporte a shaders.
   - Atualizar `README.md` documentando a nova dependência.
   - Atualizar a wiki do GitHub catalogando a dependência.
   - Commit e push no remoto privado (`origin main`).

2. **No repositório NOUSReadItLater (escopo separado, agente do consumidor):**
   - Remover a dependência direta do Glimismo do app, passando a consumi-lo transitivamente via `:designsystem`.
   - Atualizar imports e referências conforme necessário.
   - Commit e push no remoto próprio do NOUSReadItLater.
