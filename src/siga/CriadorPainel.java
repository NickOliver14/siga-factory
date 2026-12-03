package siga;

/**
 * Criador abstrato do Factory Method: cada perfil de usuário tem uma subclasse
 * que decide qual {@link Painel} concreto vai ser criado.
 *
 * <p>Com isso quem precisa de um painel recebe um {@code CriadorPainel} e não
 * precisa saber qual é o perfil nem usar {@code new} das classes concretas;
 * acrescentar um perfil novo é criar uma subclasse nova (veja o ADR 0002).</p>
 */
public abstract class CriadorPainel {

    /**
     * Cria o painel do perfil que esta subclasse representa.
     *
     * <p>É o "factory method" do padrão. As implementações atuais devolvem
     * sempre uma instância nova(nenhuma guarda ou reaproveita o painel) e
     * nunca devolvem {@code null}; quem criar um perfil novo precisa seguir
     * essa mesma regra, pois o {@link GerenciadorLogin} chama
     * {@link Painel#montar()} direto no retorno sem conferir nada.</p>
     *
     * <p>O método é {@code protected}, logo fora das subclasses ele só pode
     * ser chamado por classes do pacote {@code siga}(é o caso do
     * {@link GerenciadorLogin}).</p>
     *
     * @return painel novo do perfil, ainda não montado; nunca {@code null}
     */
    // O "factory method" — cada subclasse decide o que criar
    protected abstract Painel criarPainel();

    /**
     * Cria o painel com {@link #criarPainel()} e já monta ele no console.
     *
     * <p>Diferente do {@link GerenciadorLogin#montarPainel(CriadorPainel)} este
     * método não devolve o painel criado. Hoje o {@code Main} não chama este
     * método, pois o fluxo da demonstração passa pelo
     * {@link GerenciadorLogin}.</p>
     */
    // Método que USA o factory method, sem conhecer a classe concreta
    public void processar() {
        Painel painel = criarPainel();
        painel.montar();
    }
}