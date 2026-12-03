# ADR 0002 — Factory Method com `CriadorPainel` no lugar da `FabricaPainel`

## Contexto

Na etapa 2 eu tirei a criação do `GerenciadorLogin` e coloquei numa Simple Factory, a classe `FabricaPainel`, com um método `criar(String tipoUsuario)` que fazia um `switch` e lançava `IllegalArgumentException` para perfil desconhecido (está no commit `4db5dd7`). Isso já deixava o `GerenciadorLogin` sem `new`, porém o problema só mudou de classe pois cada perfil novo ainda exigia um `case` a mais na `FabricaPainel`.

## Decisão

Eu refatorei a `FabricaPainel` para o Factory Method e apaguei ela:

- `CriadorPainel` (classe abstrata com o método `criarPainel()` e o `processar()`)
- `CriadorPainelAluno`, `CriadorPainelProfessor` e `CriadorPainelCoordenador` (uma subclasse por perfil, cada uma devolve o seu painel)

A escolha do painel passou a ser resolvida por polimorfismo: o `GerenciadorLogin` recebe um `CriadorPainel` e chama o `criarPainel()` sem saber qual subclasse é.

## Consequências

Primeiro, nenhuma classe que já existe precisa ser alterada para acrescentar um perfil, basta criar o painel e o criador dele; foi exatamente assim que eu acrescentei a secretaria na etapa 4, e o único arquivo antigo que mudou foi o `Main`(que é quem escolhe os perfis da demonstração). Segundo, o custo é um arquivo de criador para cada painel, logo os quatro perfis de hoje somam oito classes concretas além da interface e da classe abstrata.

Fora que tem duas coisas que ficaram meio soltas. O `criarPainel()` é `protected` e o `GerenciadorLogin` só consegue chamar ele por estar no mesmo pacote `siga`; ou seja, se o gerenciador mudar de pacote o código para de compilar. Além de que o `processar()` do `CriadorPainel` faz quase o mesmo que o `montarPainel` e hoje ninguém chama ele. Por fim, o contrato do `criarPainel()` diz que ele nunca devolve `null`, mas isso não é conferido em lugar nenhum.

## Alternativa descartada

Eu considerei manter a `FabricaPainel` e só registrar os perfis num `Map` de `String` para painel, assim o `switch` sumiria. Isso diminuiria o tamanho do método, mas ainda seria preciso alterar a fábrica(ou o lugar onde o `Map` é montado) a cada perfil novo, fora que a atividade pedia justamente a troca para o Factory Method na etapa 3.
