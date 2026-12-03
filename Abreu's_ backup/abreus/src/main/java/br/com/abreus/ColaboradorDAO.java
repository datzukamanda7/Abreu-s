
package br.com.abreus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Realiza operações de acesso aos dados dos colaboradores
 * no banco de dados PostgreSQL.
 *
 * Permite cadastrar, listar, atualizar e excluir colaboradores.
 *
 * @author Equipe Abreu's
 * @version 1.0
 */
public class ColaboradorDAO {

    /**
     * Cadastra um colaborador no banco de dados.
     *
     * Primeiro insere os dados pessoais na tabela pessoa
     * e depois registra o cargo na tabela colaborador.
     *
     * As duas operações são realizadas em uma transação.
     *
     * @param colaborador objeto Colaborador com os dados do cadastro.
     */
    public void cadastrar(Colaborador colaborador) {

        String sqlPessoa = """
            INSERT INTO pessoa (nome, cpf, endereco, email, telefone)
            VALUES (?, ?, ?, ?, ?)
            RETURNING id
            """;

        String sqlColaborador = """
            INSERT INTO colaborador (id_pessoa, cargo)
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

                    stmtPessoa.setString(1, colaborador.getNome());
                    stmtPessoa.setString(2, colaborador.getCpf());
                    stmtPessoa.setString(3, colaborador.getEndereco());
                    stmtPessoa.setString(4, colaborador.getEmail());
                    stmtPessoa.setString(5, colaborador.getTelefone());

                    try (ResultSet resultado = stmtPessoa.executeQuery()) {
                        resultado.next();
                        idPessoa = resultado.getInt("id");
                    }
                }

                try (PreparedStatement stmtColaborador =
                        conexao.prepareStatement(sqlColaborador)) {

                    stmtColaborador.setInt(1, idPessoa);
                    stmtColaborador.setString(2, colaborador.getCargo());
                    stmtColaborador.executeUpdate();
                }

                conexao.commit();
                System.out.println("Colaborador cadastrado com sucesso!");

            } catch (SQLException e) {
                conexao.rollback();
                System.out.println("Erro ao cadastrar colaborador: " + e.getMessage());

            } finally {
                conexao.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Erro na conexão: " + e.getMessage());
        }
    }

    /**
     * Lista todos os colaboradores cadastrados no sistema.
     *
     * Consulta os dados das tabelas pessoa e colaborador
     * utilizando um relacionamento entre elas.
     */
    public void listar() {

        String sql = """
            SELECT p.id, p.nome, p.cpf, p.endereco,
                   p.email, p.telefone, c.cargo
            FROM pessoa p
            INNER JOIN colaborador c ON p.id = c.id_pessoa
            ORDER BY p.nome
            """;

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                return;
            }

            try (PreparedStatement stmt = conexao.prepareStatement(sql);
                 ResultSet resultado = stmt.executeQuery()) {

                System.out.println("\n===== LISTA DE COLABORADORES =====");

                while (resultado.next()) {
                    System.out.println("ID: " + resultado.getInt("id"));
                    System.out.println("Nome: " + resultado.getString("nome"));
                    System.out.println("CPF: " + resultado.getString("cpf"));
                    System.out.println("Endereço: " + resultado.getString("endereco"));
                    System.out.println("E-mail: " + resultado.getString("email"));
                    System.out.println("Telefone: " + resultado.getString("telefone"));
                    System.out.println("Cargo: " + resultado.getString("cargo"));
                    System.out.println("-----------------------------");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar colaboradores: " + e.getMessage());
        }
    }

    /**
     * Atualiza os dados pessoais e o cargo de um colaborador.
     *
     * As alterações são realizadas em uma única transação.
     *
     * @param idPessoa identificador do colaborador no banco de dados.
     * @param colaborador objeto Colaborador com os novos dados.
     */
    public void atualizar(int idPessoa, Colaborador colaborador) {

        String sqlPessoa = """
            UPDATE pessoa
            SET nome = ?, cpf = ?, endereco = ?, email = ?, telefone = ?
            WHERE id = ?
            """;

        String sqlColaborador = """
            UPDATE colaborador
            SET cargo = ?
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

                    stmt.setString(1, colaborador.getNome());
                    stmt.setString(2, colaborador.getCpf());
                    stmt.setString(3, colaborador.getEndereco());
                    stmt.setString(4, colaborador.getEmail());
                    stmt.setString(5, colaborador.getTelefone());
                    stmt.setInt(6, idPessoa);

                    linhasAtualizadas = stmt.executeUpdate();
                }

                if (linhasAtualizadas == 0) {
                    throw new SQLException("Colaborador não encontrado.");
                }

                try (PreparedStatement stmt =
                        conexao.prepareStatement(sqlColaborador)) {

                    stmt.setString(1, colaborador.getCargo());
                    stmt.setInt(2, idPessoa);

                    if (stmt.executeUpdate() == 0) {
                        throw new SQLException("Registro de colaborador não encontrado.");
                    }
                }

                conexao.commit();
                System.out.println("Colaborador atualizado com sucesso!");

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
     * Exclui um colaborador pelo seu identificador.
     *
     * A exclusão é realizada na tabela pessoa.
     * O registro correspondente em colaborador é removido
     * automaticamente pela restrição ON DELETE CASCADE.
     *
     * @param idPessoa identificador do colaborador que será excluído.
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
                    System.out.println("Colaborador excluído com sucesso!");
                } else {
                    System.out.println("Colaborador não encontrado.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao excluir colaborador: " + e.getMessage());
        }
    }
}
