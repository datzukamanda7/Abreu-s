
package br.com.abreus;

import java.util.Scanner;

public class MenuPrincipal {

    private static final Scanner scanner = new Scanner(System.in);

    private static final MoradorDAO moradorDAO = new MoradorDAO();
    private static final ColaboradorDAO colaboradorDAO = new ColaboradorDAO();

    public static void main(String[] args) {

        int opcao;

        do {
            System.out.println("\n================================");
            System.out.println("          ABREU'S");
            System.out.println(" Sistema de Regularização Fundiária");
            System.out.println("================================");
            System.out.println("1 - Listar moradores");
            System.out.println("2 - Listar colaboradores");
            System.out.println("3 - Atualizar morador");
            System.out.println("4 - Excluir morador");
            System.out.println("5 - Atualizar colaborador");
            System.out.println("6 - Excluir colaborador");
            System.out.println("7 - Cadastrar morador");
            System.out.println("8 - Cadastrar colaborador");
            System.out.println("0 - Sair");
            System.out.println("================================");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {

                    case 1:
                        moradorDAO.listar();
                        break;

                    case 2:
                        colaboradorDAO.listar();
                        break;

                    case 3:
                        atualizarMorador();
                        break;

                    case 4:
                        excluirMorador();
                        break;

                    case 5:
                        atualizarColaborador();
                        break;

                    case 6:
                        excluirColaborador();
                        break;

                    case 7:
                       cadastrarMorador();
                         break;

                    case 8:
                        cadastrarColaborador();
                        break;

                    case 0:
                        System.out.println("Encerrando o Abreu's...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (NumberFormatException e) {
                opcao = -1;
                System.out.println("Digite somente números!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void atualizarMorador() {

        System.out.print("ID do morador: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();

        System.out.print("E-mail: ");
        String email = scanner.nextLine();

        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        System.out.print("Situação: ");
        String situacao = scanner.nextLine();

        Morador morador = new Morador(
            nome, cpf, endereco, email, telefone, situacao
        );

        moradorDAO.atualizar(id, morador);
        
    }

private static void cadastrarMorador() {

    System.out.println("\n===== CADASTRO DE MORADOR =====");

    System.out.print("Nome: ");
    String nome = scanner.nextLine();

    System.out.print("CPF: ");
    String cpf = scanner.nextLine();

    System.out.print("Endereço: ");
    String endereco = scanner.nextLine();

    System.out.print("E-mail: ");
    String email = scanner.nextLine();

    System.out.print("Telefone: ");
    String telefone = scanner.nextLine();

    System.out.print("Situação: ");
    String situacao = scanner.nextLine();

    Morador morador = new Morador(
        nome, cpf, endereco, email, telefone, situacao
    );

    moradorDAO.cadastrar(morador);
}

    private static void excluirMorador() {

        System.out.print("ID do morador: ");
        int id = lerId();

        System.out.print("Confirma a exclusão? (S/N): ");
        String confirmacao = scanner.nextLine();

        if (confirmacao.equalsIgnoreCase("S")) {
            moradorDAO.excluir(id);
        } else {
            System.out.println("Exclusão cancelada.");
        }
    }

    private static void atualizarColaborador() {

        System.out.print("ID do colaborador: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();

        System.out.print("E-mail: ");
        String email = scanner.nextLine();

        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        System.out.print("Cargo: ");
        String cargo = scanner.nextLine();

        Colaborador colaborador = new Colaborador(
            nome, cpf, endereco, email, telefone, cargo
        );

        colaboradorDAO.atualizar(id, colaborador);
    }


private static void cadastrarColaborador() {

    System.out.println("\n===== CADASTRO DE COLABORADOR =====");

    System.out.print("Nome: ");
    String nome = scanner.nextLine();

    System.out.print("CPF: ");
    String cpf = scanner.nextLine();

    System.out.print("Endereço: ");
    String endereco = scanner.nextLine();

    System.out.print("E-mail: ");
    String email = scanner.nextLine();

    System.out.print("Telefone: ");
    String telefone = scanner.nextLine();

    System.out.print("Cargo: ");
    String cargo = scanner.nextLine();

    Colaborador colaborador = new Colaborador(
        nome, cpf, endereco, email, telefone, cargo
    );

    colaboradorDAO.cadastrar(colaborador);
}

    private static void excluirColaborador() {

        System.out.print("ID do colaborador: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Confirma a exclusão? (S/N): ");
        String confirmacao = scanner.nextLine();

        if (confirmacao.equalsIgnoreCase("S")) {
            colaboradorDAO.excluir(id);
        } else {
            System.out.println("Exclusão cancelada.");
        }
    }
    
private static int lerId() {

    while (true) {

        System.out.print("Digite o ID: ");
        String entrada = scanner.nextLine();

        try {
            int id = Integer.parseInt(entrada);

            if (id > 0) {
                return id;
            }

            System.out.println("O ID deve ser maior que zero.");

        } catch (NumberFormatException e) {
            System.out.println("ID inválido! Digite somente números.");
        }
    }
}

}
