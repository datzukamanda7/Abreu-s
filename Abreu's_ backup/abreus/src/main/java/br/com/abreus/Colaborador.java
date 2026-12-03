
package br.com.abreus;

/**
 * Representa um colaborador responsável por atividades
 * administrativas no sistema Abreu's.
 *
 * Herda os dados pessoais da classe Pessoa.
 *
 * @author Equipe Abreu's
 * @version 1.0
 */
public class Colaborador extends Pessoa {

    private String cargo;

    /**
     * Construtor da classe Colaborador.
     */
    public Colaborador(String nome, String cpf, String endereco,
                       String email, String telefone, String cargo) {

        super(nome, cpf, endereco, email, telefone);
        this.cargo = cargo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    /**
     * Sobrescreve o método de contato da classe Pessoa.
     */
    @Override
    public void mostraContato() {

        System.out.println("=== CONTATO DO COLABORADOR ===");
        System.out.println("Nome: " + getNome());
        System.out.println("E-mail: " + getEmail());
        System.out.println("Telefone: " + getTelefone());
        System.out.println("Cargo: " + cargo);
    }
}
