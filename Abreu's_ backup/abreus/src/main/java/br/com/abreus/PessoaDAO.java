
package br.com.abreus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Realiza operações de acesso aos dados da entidade Pessoa
 * no banco de dados PostgreSQL.
 *
 * @author Equipe Abreu's
 * @version 1.0
 */
public class PessoaDAO {

    /**
     * Cadastra uma pessoa no banco de dados.
     *
     * @param pessoa objeto Pessoa com os dados que serão cadastrados.
     */
    public void cadastrar(Pessoa pessoa) {

        String sql = """
            INSERT INTO pessoa (nome, cpf, endereco, email, telefone)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getCpf());
            stmt.setString(3, pessoa.getEndereco());
            stmt.setString(4, pessoa.getEmail());
            stmt.setString(5, pessoa.getTelefone());

            stmt.executeUpdate();

            System.out.println("Pessoa cadastrada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar pessoa: " + e.getMessage());
        }
    }
}
