package siga;

/**
 * Monta o painel inicial do usuário depois do login.
 *
 * <p>O perfil do usuário não chega mais como {@code String}: quem chama passa o
 * {@link CriadorPainel} do perfil, logo esta classe não conhece nenhum painel
 * concreto e não precisa ser alterada quando entra um perfil novo (veja o
 * ADR 0002). Não existe autenticação de verdade, o login é só simulado no
 * {@code Main}.</p>
 */
public class GerenciadorLogin {

/*
A classe GerenciadorLogin, no método montarPainel, viola o princípio OCP, 
pois é necessário modificá-la ao adicionar novos tipos de usuários.
Para resolver, pode-se utilizar Simple Factory ou Factory Method,
reduzindo o acoplamento e facilitando extensões.
*/
    // Instanciando a fábrica painel

    /**
     * Pede ao criador o painel do perfil, monta ele no console e devolve.
     *
     * <p>Atenção: o painel devolvido já foi montado(já foi impresso uma vez),
     * então chamar {@link Painel#montar()} nele de novo imprime o painel uma
     * segunda vez. Cada chamada deste método cria um painel novo.</p>
     *
     * @param factory criador do perfil que fez login(por exemplo
     *                {@link CriadorPainelAluno}); não pode ser nulo e é ele
     *                que decide qual painel concreto vai ser criado
     * @return o painel criado pelo {@code factory}, já montado
     * @throws NullPointerException se {@code factory} for nulo ou se o
     *                              {@code criarPainel} dele devolver
     *                              {@code null}
     */
    public Painel montarPainel(CriadorPainel factory) {
        // Painel painel;

        // // Violação do OCP: um novo perfil = mais um ramo condicional aqui.
        // if (tipoUsuario.equals("ALUNO")) {
        //     painel = new PainelAluno();
        // } else if (tipoUsuario.equals("PROFESSOR")) {
        //     painel = new PainelProfessor();
        // } else if (tipoUsuario.equals("COORDENADOR")) {
        //     painel = new PainelCoordenador();
        // } else {
        //     throw new IllegalArgumentException("Perfil desconhecido: " + tipoUsuario);
        // }

        // Utilização do método criar da fábrica para reconhecer o tipo do usuário e retornar
        // a classe referente a ele
        Painel painel = factory.criarPainel();  // delega a criação
        painel.montar(); // Utilizando método montar da interface painel
        return painel;
    }

}
