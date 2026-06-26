/**
 * Receiver: contém a logica real de cada acao sobre o pedido.
 * Os ConcreteCommands delegam a execucao para esta classe.
 */
public class PedidoReceiver {
    private String nomeProduto;

    public PedidoReceiver(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public void criarPedido() {
        System.out.println("[Receiver] Pedido criado para: " + nomeProduto);
    }

    public void cancelarPedido() {
        System.out.println("[Receiver] Pedido cancelado para: " + nomeProduto);
    }

    public void finalizarPedido() {
        System.out.println("[Receiver] Pedido finalizado manualmente para: " + nomeProduto);
    }
}
