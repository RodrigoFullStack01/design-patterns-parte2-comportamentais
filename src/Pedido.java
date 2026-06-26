/**
 * Objeto que representa um pedido da loja virtual.
 * Percorre a cadeia de responsabilidade para ser processado.
 */
public class Pedido {
    private String produto;
    private double valor;
    private boolean emEstoque;

    public Pedido(String produto, double valor, boolean emEstoque) {
        this.produto = produto;
        this.valor = valor;
        this.emEstoque = emEstoque;
    }

    public String getProduto()     { return produto; }
    public double getValor()       { return valor; }
    public boolean isEmEstoque()   { return emEstoque; }
}
