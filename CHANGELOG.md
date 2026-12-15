# CHANGELOG.md

Todas as mudanças notáveis deste projeto serão documentadas neste arquivo.

O formato baseia-se no [Manter um Changelog](https://keepachangelog.com/pt-br/1.0.0),
e este projeto segue o [Semantic Versioning 2.0.0](https://semver.org/spec/v2.0.0.html).

## [0.1.0] - 14/12/2026

### Adicionado
- **AGENTS.md** — Criado arquivo de instruções para agente em português com estrutura do projeto, como executar código Kotlin, pontos de entrada, convenções e avisos sobre o que agentes devem evitar
- **.gitignore** — Adicionado para ignorar o AGENTS.md, impedindo que seja commitado no repositório
- **Push** — Alterações enviadas para o repositório remoto em `https://github.com/codebyed/kotlin.git`

### Alterado
- N/A

### Depreciado
- N/A

### Removido
- N/A

### Corrigido
- N/A

## [0.1.1] - 14/12/2026 (Pós-remoção)

### Adicionado
- N/A

### Alterado
- **AGENTS.md** — Removido do rastreamento Git (`git rm --cached`) para manter como instrução local apenas para agentes. O arquivo continuaexistente na pasta do projeto, mas não será versionado nem compartilhado no Git.

### Depreciado
- N/A

### Removido
- N/A

### Corrigido
- N/A

## [0.2.0] - 15/12/2026

### Adicionado
- **Desafio POO — Banco Digital** — Novo diretório `PrimeirosPassos/src/poo/` com os quatro níveis do desafio de programação orientada a objetos:
  - `nivel_1_classes_e_objetos/desafio.kt` — classes `Cliente` e `Conta` com o método `exibir_extrato()` e teste com dois clientes
  - `nivel_2_encapsulamento/desafio.kt` — saldo privado com getter, `depositar()` e `sacar()` validando regras de negócio com exceções (`require`)
  - `nivel_3_heranca/desafio.kt` — `ContaCorrente` com cheque especial e `ContaPoupanca` com `render_juros(taxa)`, ambas herdando de `Conta` e sobrescrevendo `sacar()`
  - `nivel_4_polimorfismo/desafio.kt` — classe `Transacao`, histórico de transações por conta, classe `Banco` (`abrir_conta`, `buscar_conta`, `transferir`) e lista mista de contas exercitando polimorfismo

### Alterado
- N/A

### Depreciado
- N/A

### Removido
- N/A

### Corrigido
- N/A

## [Não Lançado]

### Adicionado
- N/A

### Alterado
- N/A

### Depreciado
- N/A

### Removido
- N/A

### Corrigido
- N/A