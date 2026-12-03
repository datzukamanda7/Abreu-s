
package br.com.abreus;

public class TesteMorador {

    public static void main(String[] args) {

        Morador morador = new Morador(
            "Pedro Oliveira",
            "987.654.321-00",
            "Rua Central, 250",
            "pedro@email.com",
            "(49) 98888-7777",
            "Ativo"
        );

        MoradorDAO moradorDAO = new MoradorDAO();

        moradorDAO.cadastrar(morador);
    }
}
