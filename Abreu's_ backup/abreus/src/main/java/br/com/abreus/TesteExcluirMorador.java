
package br.com.abreus;

public class TesteExcluirMorador {

    public static void main(String[] args) {

        // Informe o ID de um morador de teste.
        int id = 2;

        MoradorDAO dao = new MoradorDAO();

        dao.excluir(id);
    }
}
