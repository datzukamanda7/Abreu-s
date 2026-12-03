
package br.com.abreus;

public class TesteCadastro {

    public static void main(String[] args) {

        Pessoa pessoa = new Pessoa(
            "Ana Souza",
            "123.456.789-00",
            "Rua das Flores, 100",
            "ana@email.com",
            "(49) 99999-9999"
        );

        PessoaDAO pessoaDAO = new PessoaDAO();

        pessoaDAO.cadastrar(pessoa);
    }
}
