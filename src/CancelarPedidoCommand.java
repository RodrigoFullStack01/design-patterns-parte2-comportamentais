/**
 * ConcreteCommand: encapsula a acao de cancelar um pedido.
 */
public class CancelarPedidoCommand implements Command {
    private PedidoReceiver receiver;

    public CancelarPedidoCommand(PedidoReceiver receiver) {
        this.receiver = receiver;
    }

    @Override
    public void executar() {
        receiver.cancelarPedido();
    }
}
