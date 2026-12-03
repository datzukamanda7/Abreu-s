
package br.com.abreus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Realiza operações de acesso aos dados dos moradores
 * no banco de dados PostgreSQL.
 *
 * Permite cadastrar, listar, atualizar e excluir moradores.
 *
 * @author Equipe Abreu's
 * @version 1.0
 */
public class MoradorDAO {

    /**
     * Cadastra um morador no banco de dados.
     *
     * Primeiro insere os dados pessoais na tabela pessoa
     * e depois registra a situação na tabela morador.
     *
     * As duas operações são realizadas em uma transação.
     *
     * @param morador objeto Morador com os dados do cadastro.
     */
    public void cadastrar(Morador morador) {

        String sqlPessoa = """
            INSERT INTO pessoa (nome, cpf, endereco, email, telefone)
            VALUES (?, ?, ?, ?, ?)
            RETURNING id
            """;

        String sqlMorador = """
            INSERT INTO morador (id_pessoa, situacao)
            VALUES (?, ?)
            """;

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                return;
            }

            conexao.setAutoCommit(false);

            try {
                int idPessoa;

                try (PreparedStatement stmtPessoa =
                        conexao.prepareStatement(sqlPessoa)) {

                    stmtPessoa.setString(1, morador.getNome());
                    stmtPessoa.setString(2, morador.getCpf());
                    stmtPessoa.setString(3, morador.getEndereco());
                    stmtPessoa.setString(4, morador.getEmail());
                    stmtPessoa.setString(5, morador.getTelefone());

                    try (ResultSet resultado = stmtPessoa.executeQuery()) {
                        resultado.next();
                        idPessoa = resultado.getInt("id");
                    }
                }

                try (PreparedStatement stmtMorador =
                        conexao.prepareStatement(sqlMorador)) {

                    stmtMorador.setInt(1, idPessoa);
                    stmtMorador.setString(2, morador.getSituacao());
                    stmtMorador.executeUpdate();
                }

                conexao.commit();
                System.out.println("Morador cadastrado com sucesso!");

            } catch (SQLException e) {
                conexao.rollback();
                System.out.println("Erro ao cadastrar morador: " + e.getMessage());

            } finally {
                conexao.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Erro na conexão: " + e.getMessage());
        }
    }

    /**
     * Lista todos os moradores cadastrados no sistema.
     *
     * Consulta os dados das tabelas pessoa e morador
     * utilizando um relacionamento entre elas.
     */
    public void listar() {

        String sql = """
            SELECT p.id, p.nome, p.cpf, p.endereco,
                   p.email, p.telefone, m.situacao
            FROM pessoa p
            INNER JOIN morador m ON p.id = m.id_pessoa
            ORDER BY p.nome
            """;

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                return;
            }

            try (PreparedStatement stmt = conexao.prepareStatement(sql);
                 ResultSet resultado = stmt.executeQuery()) {

                System.out.println("\n===== LISTA DE MORADORES =====");

                while (resultado.next()) {
                    System.out.println("ID: " + resultado.getInt("id"));
                    System.out.println("Nome: " + resultado.getString("nome"));
                    System.out.println("CPF: " + resultado.getString("cpf"));
                    System.out.println("Endereço: " + resultado.getString("endereco"));
                    System.out.println("E-mail: " + resultado.getString("email"));
                    System.out.println("Telefone: " + resultado.getString("telefone"));
                    System.out.println("Situação: " + resultado.getString("situacao"));
                    System.out.println("-----------------------------");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar moradores: " + e.getMessage());
        }
    }

    /**
     * Atualiza os dados pessoais e a situação de um morador.
     *
     * As alterações são realizadas em uma única transação.
     *
     * @param idPessoa identificador do morador no banco de dados.
     * @param morador objeto Morador com os novos dados.
     */
    public void atualizar(int idPessoa, Morador morador) {

        String sqlPessoa = """
            UPDATE pessoa
            SET nome = ?, cpf = ?, endereco = ?, email = ?, telefone = ?
            WHERE id = ?
            """;

        String sqlMorador = """
            UPDATE morador
            SET situacao = ?
            WHERE id_pessoa = ?
            """;

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                return;
            }

            conexao.setAutoCommit(false);

            try {
                int linhasAtualizadas;

                try (PreparedStatement stmt =
                        conexao.prepareStatement(sqlPessoa)) {

                    stmt.setString(1, morador.getNome());
                    stmt.setString(2, morador.getCpf());
                    stmt.setString(3, morador.getEndereco());
                    stmt.setString(4, morador.getEmail());
                    stmt.setString(5, morador.getTelefone());
                    stmt.setInt(6, idPessoa);

                    linhasAtualizadas = stmt.executeUpdate();
                }

                if (linhasAtualizadas == 0) {
                    throw new SQLException("Morador não encontrado.");
                }

                try (PreparedStatement stmt =
                        conexao.prepareStatement(sqlMorador)) {

                    stmt.setString(1, morador.getSituacao());
                    stmt.setInt(2, idPessoa);

                    int resultado = stmt.executeUpdate();

                    if (resultado == 0) {
                        throw new SQLException("Registro de morador não encontrado.");
                    }
                }

                conexao.commit();
                System.out.println("Morador atualizado com sucesso!");

            } catch (SQLException e) {
                conexao.rollback();
                System.out.println("Erro ao atualizar: " + e.getMessage());

            } finally {
                conexao.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Erro na conexão: " + e.getMessage());
        }
    }

    /**
     * Exclui um morador pelo seu identificador.
     *
     * A exclusão é realizada na tabela pessoa.
     * O registro correspondente em morador é removido
     * automaticamente pela restrição ON DELETE CASCADE.
     *
     * @param idPessoa identificador do morador que será excluído.
     */
    public void excluir(int idPessoa) {

        String sql = """
            DELETE FROM pessoa
            WHERE id = ?
            """;

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                return;
            }

            try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

                stmt.setInt(1, idPessoa);

                int resultado = stmt.executeUpdate();

                if (resultado > 0) {
                    System.out.println("Morador excluído com sucesso!");
                } else {
                    System.out.println("Morador não encontrado.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao excluir morador: " + e.getMessage());
        }
    }
}
