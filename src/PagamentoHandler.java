/**
 * ConcreteHandler: verifica se o valor do pedido e valido e aprova o pagamento.
 */
public class PagamentoHandler extends Handler {
    @Override
    public void processar(Pedido pedido) {
        if (pedido.getValor() <= 0) {
            System.out.println("[Pagamento] ERRO: Valor invalido (R$ " + pedido.getValor() + "). Pedido bloqueado.");
            return;
        }
        System.out.println("[Pagamento] OK: Pagamento de R$ " + pedido.getValor() + " aprovado.");
        if (proximo != null) {
            proximo.processar(pedido);
        }
    }
}
