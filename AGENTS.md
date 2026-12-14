# AGENTS.md: Repositório de Aprendizado em Kotlin

## Estrutura do Projeto

Este repositório contém dois diretórios independentes de exercícios em Kotlin:

- **`PrimeirosPassos/`** — primeiros passos em Kotlin (E/S básica, data classes, expressões `when`)
- **`aula_03/`** — lição 3 (funções, funções de ordem superior, segurança nula, conversões de tipo)

Cada diretório é um conjunto autônomo de arquivos `.kt` com seu próprio ponto de entrada `Main.kt`. Não há **sistema de build** (nenhum Gradle, nenhum Maven) — os arquivos são executados diretamente.

## Como Executar Código Kotlin

### Via `kotlinc` (linha de comando)

Do diretório raiz, compile e execute um arquivo específico:

```bash
# PrimeirosPassos
kotlinc -cp PrimeirosPassos/src PrimeirosPassos/src/Main.kt -include-runtime -out PrimeirosPassos/bin/Main.jar && java -jar PrimeirosPassos/bin/Main.jar

# aula_03
kotlinc -cp aula_03/src aula_03/src/Main.kt -include-runtime -out aula_03/bin/Main.jar && java -jar aula_03/bin/Main.jar
```

### Via IntelliJ IDEA

Abra o arquivo `.iml` em qualquer um dos diretórios `PrimeirosPassos/` ou `aula_03/` e use a configuração de execução interna. Cada `Main.kt` é o ponto de entrada do seu respectivo diretório.

## Diretórios e Pontos de Entrada

| Diretório | Ponto de Entrada | Descrição |
|---|---|---|
| `PrimeirosPassos/src/Main.kt` | `main()` | Entrada/saída básica (leia nome e idade) |
| `PrimeirosPassos/src/desafio_1/desafio.kt` | `main()` | Carrinho de compras: lista de produtos, cálculo do total, saída formatada |
| `PrimeirosPassos/src/desafio_2/desafio.kt` | `main()` | Taxa de estacionamento: R$ 10,00 na primeira hora e R$ 4,00 em horas extras; validação de mínimo 1 hora |
| `PrimeirosPassos/src/estrutura_condicinal_when/estruturaWhen.kt` | `main()` | Expressão `when` com intervalos |
| `aula_03/src/Main.kt` | `main()` | Loop e demonstração de print |
| `aula_03/src/aula_03/funcoes.kt` | `main()` | Funções básicas: soma, subtração, multiplicação, divisão (sobrecargas Int e Double) |
| `aula_03/src/aula_03/funcoes_anonimas.kt` | `main()` | Valores de funções anônimas |
| `aula_03/src/aula_03/conversoes.kt` | `main()` | Conversões de tipo: toInt(), toIntOrNull(), toDouble(), toInt() |
| `aula_03/src/aula_03/funcoes_de_ordem_superior.kt` | `main()` | Funções de ordem superior que recebem `(Number, Number) -> Double` |
| `aula_03/src/aula_03/protecoes_contra_nulo.kt` | `main()` | Segurança nula com chamada segura `?.` |

## Curiosidades e Convenções

- **Nenhum sistema de build** — cada arquivo `.kt` é autônomo. A declaração `package` corresponde à estrutura de diretórios sob `src/`.
- **`fun main()`** é o ponto de entrada em todos os arquivos. Apenas um `main()` por runtime.
- **Data classes** usam o padrão `private data class` (modificador de visibilidade antes de `data class`).
- **Segurança nula** usa a sintaxe do Kotlin `?` (`String?`, chamada segura `?.`).
- **`when`** substitui o `switch` do Java. Intervalos usam a palavra-chave `in` (`1 .. 100`).
- **Strings formatadas** usam `"%.2f".format(valor)` para saída de moeda com 2 casas decimais.

## O que um Agente Não Deve Fazer

- ❌ Não procure por `build.gradle`, `pom.xml` ou qualquer configuração de task runner — eles não existem.
- ❌ Não tente os comandos `mvn` ou `gradlew` — falharão.
- ❌ Não assuma um escopo de projeto único — cada diretório é independente. Executar arquivos de `PrimeirosPassos/` e `aula_03/` na mesma chamada `kotlinc` pode causar conflitos de pacote.

## Convenções de Versionamento (Semantic Versioning)

Este repositório segue o [Semantic Versioning 2.0.0](https://semver.org/spec/v2.0.0.html).

- **Versões MAJOR (0.x.y)**: Mudanças incompatíveis na API ou quebra de compatibilidade. Como este é um repositório de aprendizado, ainda estamos na versão 0.x.
- **Versões MINOR (x.0.z)**: Adicionais funcionalidades de forma compatível verso trás. Cada novo diretório de exercícios ou arquivo `.kt` significativo incrementa a versão MINOR.
- **Versões PATCH (x.y.0)**: Correções de bugs, melhorias menores, atualizações de documentação que não alteram a API.

Exemplo de numeração:
- `0.1.0` — Versão inicial com os primeiros exercícios (AGENTS.md, .gitignore)
- `0.2.0` — Adicionado novo diretório de exercícios ou funcionalidade importante
- `1.0.0` — Versão estável 1.0, API congelada

Para incrementos, atualize:
1. `CHANGELOG.md` com a versão e data
2. `AGENTS.md` se houver mudanças nas convenções
3. Tag no Git correspondente (ex: `git tag 0.1.0 -m "Versão inicial"`)