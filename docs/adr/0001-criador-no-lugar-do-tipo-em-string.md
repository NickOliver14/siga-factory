# ADR 0001 — `GerenciadorLogin` recebe um `CriadorPainel` em vez do tipo em `String`

## Contexto

No código inicial o `GerenciadorLogin.montarPainel` recebia o tipo do usuário como `String` e decidia o painel com uma cadeia de `if/else` que dava `new PainelAluno()`, `new PainelProfessor()` ou `new PainelCoordenador()` (o trecho continua comentado dentro do método). Ou seja, a classe que cuida do login conhecia todos os painéis concretos e cada perfil novo virava mais um ramo nesse método, o que viola o princípio aberto/fechado (é o que eu anotei no `analise.md`, etapa 1).

## Decisão

Eu troquei o parâmetro do `montarPainel` de `String tipoUsuario` para `CriadorPainel factory`. Com isso o `GerenciadorLogin` só pede o painel ao criador, chama o `montar` e devolve o painel, sem nenhum `new` de classe concreta e sem `if`. Quem escolhe o criador do perfil é quem chama o método, que hoje é o `Main`.

## Consequências

Primeiro, o `GerenciadorLogin` parou de depender dos painéis concretos e não precisa mais ser alterado quando entra um perfil novo (a entrada da secretaria na etapa 4 mostra isso na prática, pois eu só criei o `PainelSecretaria` e o `CriadorPainelSecretaria`). Segundo, o erro de perfil desconhecido sumiu, pois não tem mais como passar um "SECRETARI" escrito errado; o que pode acontecer agora é passar `null`, e aí o método lança `NullPointerException` sem mensagem nenhuma.

Por fim, o custo é que a decisão de qual perfil usar só mudou de lugar. Hoje o `Main` cria o criador direto no código, mas num login de verdade o perfil viria do banco como texto e alguém ainda teria que transformar esse texto no criador certo; honestamente essa parte não existe no projeto e ficaria fora do `GerenciadorLogin`.

## Alternativa descartada

Eu pensei em manter a `String` e só trocar a cadeia de `if/else` por um `switch` dentro do próprio `GerenciadorLogin`. Em tese isso deixaria o código mais limpo, mas não resolveria o acoplamento visto que a classe continuaria dando `new` em cada painel e teria que ser alterada a cada perfil novo.
