
package br.com.abreus;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gerencia a conexão entre o sistema Abreu's
 * e o banco de dados PostgreSQL.
 *
 * @author Equipe Abreu's
 * @version 1.0
 */
public class Conexao {

    private static final String URL = "jdbc:postgresql://localhost:5432/abreusys";
    private static final String USUARIO = "postgres";
    private static final String SENHA = "123";

/**
 * Estabelece uma conexão com o banco de dados.
 *
 * @return conexão com PostgreSQL ou null caso ocorra um erro.
 */
    public static Connection conectar() {
        try {
            Connection conexao = DriverManager.getConnection(
                URL, USUARIO, SENHA
            );

            System.out.println("Conexão com o banco realizada com sucesso!");
            return conexao;

        } catch (SQLException e) {
            System.out.println("Erro ao conectar com o banco: " + e.getMessage());
            return null;
        }
    }
}
