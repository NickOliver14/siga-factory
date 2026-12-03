package siga;

/**
 * Produto concreto: painel inicial exibido para o perfil SECRETARIA.
 *
 * <p>Eu criei esta classe na etapa 4 da atividade junto com o
 * {@link CriadorPainelSecretaria}, sem alterar nenhuma classe que já existia
 * (veja o ADR 0002).</p>
 */
public class PainelSecretaria implements Painel {

    /**
     * Imprime no console o título do painel e as três opções do perfil
     * SECRETARIA(Meus Documentos, Pagamento de contas e Atendimento).
     */
    @Override
    public void montar() {
        System.out.println("=== Painel do Secretária ===");
        System.out.println("- Meus Documentos");
        System.out.println("- Pagamento de contas");
        System.out.println("- Atendimento");
    }
}
