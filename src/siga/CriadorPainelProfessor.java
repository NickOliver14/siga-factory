package siga;

/**
 * Criador concreto do perfil PROFESSOR: cria um {@link PainelProfessor}.
 */
public class CriadorPainelProfessor extends CriadorPainel {
    /**
     * Cria um {@link PainelProfessor} novo a cada chamada.
     *
     * @return painel do perfil PROFESSOR, ainda não montado
     */
    @Override
    protected Painel criarPainel() {
        return new PainelProfessor();
    }
}