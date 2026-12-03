package siga;

/**
 * Criador concreto do perfil SECRETARIA: cria um {@link PainelSecretaria}.
 *
 * <p>Eu acrescentei este criador na etapa 4 sem alterar o
 * {@link GerenciadorLogin} nem os outros criadores, o que mostra que o
 * sistema ficou aberto para extensão (veja o ADR 0002).</p>
 */
public class CriadorPainelSecretaria extends CriadorPainel {
    /**
     * Cria um {@link PainelSecretaria} novo a cada chamada.
     *
     * @return painel do perfil SECRETARIA, ainda não montado
     */
    @Override
    protected Painel criarPainel() {
        return new PainelSecretaria();
    }
}