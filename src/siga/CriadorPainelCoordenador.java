package siga;

/**
 * Criador concreto do perfil COORDENADOR: cria um {@link PainelCoordenador}.
 */
public class CriadorPainelCoordenador extends CriadorPainel {
    /**
     * Cria um {@link PainelCoordenador} novo a cada chamada.
     *
     * @return painel do perfil COORDENADOR, ainda não montado
     */
    @Override
    protected Painel criarPainel() {
        return new PainelCoordenador();
    }
}