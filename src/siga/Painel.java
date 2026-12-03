package siga;

/**
 * Sistema de Gestão Acadêmica Simplificado (SIGA)
 * Técnicas de Programação II - Fatec de Porto Ferreira
 * Atividade prática da Aula 5 (Factory Method / Simple Factory).
 *
 * Produto: contrato comum a todos os painéis iniciais do sistema.
 * Cada perfil de usuário (aluno, professor, coordenador e secretaria) recebe,
 * ao logar, um painel que implementa esta interface.
 *
 * Esta interface já está pronta e NÃO precisa ser alterada na atividade —
 * ela é o "Produto" no vocabulário do padrão Factory Method.
 *
 * <p>Quem cria o painel certo para cada perfil é uma subclasse de
 * {@link CriadorPainel}, logo o {@link GerenciadorLogin} só conhece esta
 * interface e não as classes concretas (veja o ADR 0002).</p>
 */
public interface Painel {

    /**
     * Monta e exibe o painel inicial do usuário.
     *
     * <p>Exibir aqui quer dizer imprimir no console com {@code System.out}: um
     * título e as opções do perfil, uma por linha. Não existe tela de verdade
     * nem estado guardado, ou seja, cada chamada imprime o painel inteiro de
     * novo e chamar duas vezes mostra ele duas vezes.</p>
     */
    void montar();
}
