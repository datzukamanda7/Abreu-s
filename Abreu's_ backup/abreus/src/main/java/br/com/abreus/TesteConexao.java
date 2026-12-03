
package br.com.abreus;

import java.sql.Connection;
import java.sql.SQLException;

public class TesteConexao {

    public static void main(String[] args) {

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                System.out.println("Não foi possível conectar ao banco.");
                return;
            }

            System.out.println("Teste concluído!");
            System.out.println("O Java está conectado ao PostgreSQL.");

        } catch (SQLException e) {
            System.out.println("Erro ao fechar a conexão: " + e.getMessage());
        }
    }
}
