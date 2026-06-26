/**
 * ConcreteCommand: encapsula a acao de criar um pedido.
 * Delega a execucao ao PedidoReceiver.
 */
public class CriarPedidoCommand implements Command {
    private PedidoReceiver receiver;

    public CriarPedidoCommand(PedidoReceiver receiver) {
        this.receiver = receiver;
    }

    @Override
    public void executar() {
        receiver.criarPedido();
    }
}
