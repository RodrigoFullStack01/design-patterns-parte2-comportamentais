/**
 * ConcreteCommand: encapsula a acao de finalizar um pedido manualmente.
 */
public class FinalizarPedidoCommand implements Command {
    private PedidoReceiver receiver;

    public FinalizarPedidoCommand(PedidoReceiver receiver) {
        this.receiver = receiver;
    }

    @Override
    public void executar() {
        receiver.finalizarPedido();
    }
}
