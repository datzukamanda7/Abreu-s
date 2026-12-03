
package br.com.abreus;

/**
 * Classe principal do sistema Abreu's.
 */
public class App {

    public static void main(String[] args) {

        Pessoa pessoa1 = new Pessoa(
            "João Silva",
            "12345678900",
            "Rua Central, 100",
            "joao@email.com",
            "49999999999"
        );

        Pessoa pessoa2 = new Morador(
            "Maria Souza",
            "98765432100",
            "Rua das Flores, 200",
            "maria@email.com",
            "49988888888",
            "Ativo"
        );

        Pessoa pessoa3 = new Colaborador(
            "Carlos Oliveira",
            "11122233344",
            "Rua Brasil, 300",
            "carlos@email.com",
            "49977777777",
            "Administrador"
        );

        // Array de pessoas: demonstra polimorfismo
        Pessoa[] pessoas = {pessoa1, pessoa2, pessoa3};

        for (Pessoa pessoa : pessoas) {

            pessoa.mostraContato();

            System.out.println("----------------------------");
        }
    }
}
