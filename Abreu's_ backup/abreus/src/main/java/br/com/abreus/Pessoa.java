
package br.com.abreus;

/**
 * Representa uma pessoa cadastrada no sistema Abreu's.
 *
 * Esta classe contém os dados comuns de moradores
 * e colaboradores.
 *
 * @author Equipe Abreu's
 * @version 1.0
 */
public class Pessoa {

    // Atributos privados: conceito de encapsulamento
    private String nome;
    private String cpf;
    private String endereco;
    private String email;
    private String telefone;

    /**
     * Construtor da classe Pessoa.
     */
    public Pessoa(String nome, String cpf, String endereco,
                  String email, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
        this.email = email;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    /**
     * Exibe os dados de contato da pessoa.
     */
    public void mostraContato() {
        System.out.println("Nome: " + nome);
        System.out.println("E-mail: " + email);
        System.out.println("Telefone: " + telefone);
    }
}
