package siga;

/**
 * Produto concreto: painel inicial exibido para o perfil ALUNO.
 * (Código inicial da atividade — esta classe está pronta.)
 */
public class PainelAluno implements Painel {

    /**
     * Imprime no console o título do painel e as três opções do perfil
     * ALUNO(Minhas disciplinas, Notas e frequência e Histórico escolar).
     */
    @Override
    public void montar() {
        System.out.println("=== Painel do Aluno ===");
        System.out.println("- Minhas disciplinas");
        System.out.println("- Notas e frequência");
        System.out.println("- Histórico escolar");
    }
}
