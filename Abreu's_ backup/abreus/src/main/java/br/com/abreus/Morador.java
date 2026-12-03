package br.com.abreus;
/**
 * Representa um morador cadastrado no sistema Abreu's.
 *
 * Herda os dados pessoais da classe Pessoa.
 *
 * @author Equipe Abreu's
 * @version 1.0
 */
public class Morador extends Pessoa {

    private String situacao;

    /**
     * Construtor da classe Morador.
     */
    public Morador(String nome, String cpf, String endereco,
                   String email, String telefone, String situacao) {

        super(nome, cpf, endereco, email, telefone);
        this.situacao = situacao;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    /**
     * Sobrescreve o método de contato da classe Pessoa.
     */
    @Override
    public void mostraContato() {

        System.out.println("=== CONTATO DO MORADOR ===");
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("E-mail: " + getEmail());
        System.out.println("Telefone: " + getTelefone());
        System.out.println("Situação: " + situacao);
    }
}
