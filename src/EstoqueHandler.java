/**
 * ConcreteHandler: verifica disponibilidade do produto em estoque.
 */
public class EstoqueHandler extends Handler {
    @Override
    public void processar(Pedido pedido) {
        if (!pedido.isEmEstoque()) {
            System.out.println("[Estoque] ERRO: Produto '" + pedido.getProduto() + "' fora de estoque. Pedido bloqueado.");
            return;
        }
        System.out.println("[Estoque] OK: Produto reservado no estoque.");
        if (proximo != null) {
            proximo.processar(pedido);
        }
    }
}
