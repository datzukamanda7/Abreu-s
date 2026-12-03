
package br.com.abreus;

public class TesteColaborador {

    public static void main(String[] args) {

        Colaborador colaborador = new Colaborador(
            "Marcos Silva",
            "111.222.333-44",
            "Rua das Palmeiras, 80",
            "marcos@email.com",
            "(49) 97777-6666",
            "Administrador"
        );

        ColaboradorDAO colaboradorDAO = new ColaboradorDAO();

        colaboradorDAO.cadastrar(colaborador);
    }
}
