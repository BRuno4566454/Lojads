package Banco;

public class Loja {

    public static void main(String[] args) {

        Produto produto = new Produto(
            "Blusa de time",
            "M",
            45.90
        );

        Cliente cliente = new Cliente(
            "Brnuo",
            "Bruno123",
            "Ouro"
        );

        Pedido pedido = new Pedido(
            993,
            cliente,
            produto
        );

        pedido.imprimirRecibo();
    }
}


