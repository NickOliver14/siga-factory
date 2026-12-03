# siga-factory

## 1. O que é isto

É uma parte do SIGA que mostra o painel inicial de cada usuário depois do login, com as opções de acordo com o perfil dele(aluno, professor, coordenador ou secretaria). Eu refatorei o código inicial da aula usando primeiro uma Simple Factory e depois o Factory Method, e no fim acrescentei o perfil da secretaria sem alterar as classes que já existiam.

## 2. Como eu executo?

Requer **JDK 17 ou superior**. Nada além disso: sem Maven, sem internet.

```bash
javac -encoding UTF-8 -d bin src/siga/*.java
java -cp bin siga.Main
```

Saída esperada:

```
=== SIGA - Atividade Factory ===

=== Painel do Aluno ===
- Minhas disciplinas
- Notas e frequência
- Histórico escolar

=== Painel do Professor ===
- Minhas turmas
- Lançamento de notas
- Diário de classe

=== Painel do Coordenador ===
- Turmas do curso
- Relatórios de desempenho
- Gestão de professores

=== Painel do Secretária ===
- Meus Documentos
- Pagamento de contas
- Atendimento
```

Para gerar a documentação navegável:

```bash
javadoc -d docs/api -sourcepath src -encoding UTF-8 siga
```

## 3. Como está organizado?

```
siga-factory/
├── README.md                          este documento(explica o projeto e como rodar)
├── Rascunho.md                        as etapas da ficha de atividade da aula
├── analise.md                         minha resposta da etapa 1 sobre o acoplamento do GerenciadorLogin
├── diagrama.md                        diagrama de classes completo da solução final(etapa 5)
├── docs/adr/                          registros das decisões que eu tomei na refatoração
└── src/siga/
    ├── Painel.java                    interface que todo painel tem que seguir(veio pronta da aula)
    ├── PainelAluno.java               painel do aluno(veio pronto da aula)
    ├── PainelProfessor.java           painel do professor(veio pronto da aula)
    ├── PainelCoordenador.java         painel do coordenador(veio pronto da aula)
    ├── PainelSecretaria.java          painel da secretaria, que eu criei na etapa 4
    ├── CriadorPainel.java             criador abstrato; cada subclasse decide qual painel criar
    ├── CriadorPainelAluno.java        cria o PainelAluno
    ├── CriadorPainelProfessor.java    cria o PainelProfessor
    ├── CriadorPainelCoordenador.java  cria o PainelCoordenador
    ├── CriadorPainelSecretaria.java   cria o PainelSecretaria(entrou sem alterar nada que já existia)
    ├── GerenciadorLogin.java          recebe o criador do perfil, monta o painel e devolve ele
    └── Main.java                      demonstração que simula o login dos quatro perfis em sequência
```

A pergunta que eu quis responder com esse diagrama é: o que o `GerenciadorLogin` precisa conhecer para montar o painel de um perfil, e o que eu tenho que criar para acrescentar um perfil novo?

```mermaid
classDiagram
    class GerenciadorLogin {
        +montarPainel(CriadorPainel) Painel
    }
    class CriadorPainel {
        <<abstract>>
        #criarPainel() Painel
    }
    class Painel {
        <<interface>>
        +montar() void
    }
    GerenciadorLogin ..> CriadorPainel : recebe por parâmetro
    GerenciadorLogin ..> Painel : chama montar()
    CriadorPainel <|-- CriadorPainelAluno
    CriadorPainel <|-- CriadorPainelSecretaria
    Painel <|.. PainelAluno
    Painel <|.. PainelSecretaria
    CriadorPainelAluno ..> PainelAluno : cria
    CriadorPainelSecretaria ..> PainelSecretaria : cria
```

Em resumo, o `GerenciadorLogin` só conhece o `CriadorPainel` e a interface `Painel`, logo para um perfil novo basta eu criar o painel e o criador dele e passar o criador no `Main`(foi assim que a secretaria entrou).

## 4. Quais decisões de projeto foram tomadas?

| Decisão | Por quê | Registro |
|---|---|---|
| O `montarPainel` recebe um `CriadorPainel` e não mais o tipo em `String` | o `GerenciadorLogin` dava `new` em cada painel dentro de um `if/else`, logo cada perfil novo exigia alterar o método | [ADR 0001](docs/adr/0001-criador-no-lugar-do-tipo-em-string.md) |
| Troquei a Simple Factory `FabricaPainel` pelo Factory Method com `CriadorPainel` | com a fábrica o `switch` só mudou de classe e ainda precisava de um `case` novo a cada perfil | [ADR 0002](docs/adr/0002-factory-method-com-criador-painel.md) |
| Entrei com o perfil SECRETARIA só com duas classes novas | era a prova de que o sistema ficou aberto para extensão sem mexer no que já funcionava | `Rascunho.md`, etapa 4 (commit `c279ed3`) |

## 5. O que ainda não está pronto?

- Não tem login de verdade. O `Main` escolhe o criador de cada perfil direto no código, então ainda falta o trecho que transformaria o perfil vindo do usuário(um texto) no criador certo (está registrado no ADR 0001).
- O `processar()` do `CriadorPainel` faz quase o mesmo que o `montarPainel` do `GerenciadorLogin` e hoje ninguém chama ele.
- O `GerenciadorLogin` só consegue chamar o `criarPainel()` por estar no mesmo pacote, visto que o método é `protected` (ADR 0002).
- O título do painel da secretaria sai como "Painel do Secretária", ou seja, com o artigo errado.
- O `GerenciadorLogin` ainda guarda o `if/else` antigo comentado dentro do `montarPainel`.

## 6. Sobre os dois avisos do Javadoc

Quando eu rodo o `javadoc` aparecem dois avisos de `no comment` que foram deixados de propósito: Classe `Main` (é só a demonstração, não tem regra nenhuma), `main` do `Main` (é o que roda os quatro logins em sequência)
