package br.com.abreus;

public class TesteListarColaboradores {

    public static void main(String[] args) {

        ColaboradorDAO colaboradorDAO = new ColaboradorDAO();

        colaboradorDAO.listar();
    }
}
