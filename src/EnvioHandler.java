/**
 * ConcreteHandler: etapa final da cadeia — confirma o envio ao cliente.
 */
public class EnvioHandler extends Handler {
    @Override
    public void processar(Pedido pedido) {
        System.out.println("[Envio] OK: Pedido de '" + pedido.getProduto() + "' enviado ao cliente com sucesso!");
        if (proximo != null) {
            proximo.processar(pedido);
        }
    }
}
