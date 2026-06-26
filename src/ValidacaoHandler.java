/**
 * ConcreteHandler: valida se o pedido contem informacoes basicas obrigatorias.
 */
public class ValidacaoHandler extends Handler {
    @Override
    public void processar(Pedido pedido) {
        if (pedido.getProduto() == null || pedido.getProduto().isEmpty()) {
            System.out.println("[Validacao] ERRO: Produto nao informado. Pedido bloqueado.");
            return;
        }
        System.out.println("[Validacao] OK: Pedido validado com sucesso.");
        if (proximo != null) {
            proximo.processar(pedido);
        }
    }
}
