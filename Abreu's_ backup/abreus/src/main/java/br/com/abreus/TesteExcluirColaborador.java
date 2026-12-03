
package br.com.abreus;

public class TesteExcluirColaborador {

    public static void main(String[] args) {

        // Informe o ID de um colaborador de teste.
        int id = 3;

        ColaboradorDAO dao = new ColaboradorDAO();

        dao.excluir(id);
    }
}



