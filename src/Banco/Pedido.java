
package Banco;

public class Pedido {

private int numeroPedido;
    private Cliente comprador;
    private Produto item;

    public Pedido(int numeroPedido, Cliente comprador, Produto item) {
        this.numeroPedido = numeroPedido;
        this.comprador = comprador;
        this.item = item;
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public Cliente getComprador() {
        return comprador;
    }

    public Produto getItem() {
        return item;
    }

    public void setNumeroPedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public void setComprador(Cliente comprador) {
        this.comprador = comprador;
    }

    public void setItem(Produto item) {
        this.item = item;
    }

    public void imprimirRecibo() {
        System.out.println("=====RECIBO DO PEDIDO=====");
        System.out.println("Número do pedido: " + numeroPedido);
        System.out.println("Cliente: " + comprador.getNickname());
        System.out.println("Nível Vip: " + comprador.getNivelVip());
        System.out.println("Produto: " + item.getDescricao());
        System.out.println("Tamanho: " + item.getTamanho());
        System.out.println("Preço: R$ " + item.getPreco());
        System.out.println("===========================");
    }
    
}
