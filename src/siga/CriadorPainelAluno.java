package siga;

/**
 * Criador concreto do perfil ALUNO: cria um {@link PainelAluno}.
 */
public class CriadorPainelAluno extends CriadorPainel {
    /**
     * Cria um {@link PainelAluno} novo a cada chamada.
     *
     * @return painel do perfil ALUNO, ainda não montado
     */
    @Override
    protected Painel criarPainel() {
        return new PainelAluno();
    }
}