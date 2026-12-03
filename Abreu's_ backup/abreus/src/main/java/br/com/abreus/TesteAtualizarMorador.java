package br.com.abreus;

public class TesteAtualizarMorador {

    public static void main(String[] args) {

        // Substitua pelo ID de um morador existente no banco.
        int id = 2;

        Morador morador = new Morador(
            "Pedro Oliveira",
            "987.654.321-00",
            "Rua Nova, 300",
            "pedro.novo@email.com",
            "(49) 98888-7777",
            "Ativo"
        );

        MoradorDAO dao = new MoradorDAO();

        dao.atualizar(id, morador);
    }
}
