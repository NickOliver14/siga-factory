package siga;

/**
 * Produto concreto: painel inicial exibido para o perfil PROFESSOR.
 * (Código inicial da atividade — esta classe está pronta.)
 */
public class PainelProfessor implements Painel {

    /**
     * Imprime no console o título do painel e as três opções do perfil
     * PROFESSOR(Minhas turmas, Lançamento de notas e Diário de classe).
     */
    @Override
    public void montar() {
        System.out.println("=== Painel do Professor ===");
        System.out.println("- Minhas turmas");
        System.out.println("- Lançamento de notas");
        System.out.println("- Diário de classe");
    }
}
