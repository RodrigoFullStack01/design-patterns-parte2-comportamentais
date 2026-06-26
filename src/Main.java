/**
 * Client: monta a estrutura, instancia os objetos e demonstra o funcionamento
 * dos padroes Command e Chain of Responsibility integrados.
 */
public class Main {
    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("   SHOPFLOW - SISTEMA DE PEDIDOS");
        System.out.println("==========================================");
        System.out.println();

        // =============================================
        // PADRAO COMMAND
        // =============================================
        System.out.println("--- [ PADRAO COMMAND ] ---");
        System.out.println();

        // Receiver: sabe como executar as acoes
        PedidoReceiver receiver = new PedidoReceiver("Notebook Dell Inspiron");

        // Invoker: dispara comandos sem saber o que eles fazem
        BotaoInvoker invoker = new BotaoInvoker();

        // Client cria os comandos e os envia ao invoker
        Command criar     = new CriarPedidoCommand(receiver);
        Command cancelar  = new CancelarPedidoCommand(receiver);
        Command finalizar = new FinalizarPedidoCommand(receiver);

        invoker.executarComando(criar);
        invoker.executarComando(cancelar);
        invoker.executarComando(finalizar);
        invoker.exibirHistorico();

        System.out.println();

        // =============================================
        // PADRAO CHAIN OF RESPONSIBILITY
        // =============================================
        System.out.println("--- [ PADRAO CHAIN OF RESPONSIBILITY ] ---");
        System.out.println();

        // Montando a cadeia: validacao -> pagamento -> estoque -> envio
        Handler validacao = new ValidacaoHandler();
        Handler pagamento = new PagamentoHandler();
        Handler estoque   = new EstoqueHandler();
        Handler envio     = new EnvioHandler();

        validacao.setProximo(pagamento);
        pagamento.setProximo(estoque);
        estoque.setProximo(envio);

        // Cenario 1: pedido completamente valido
        System.out.println(">> Cenario 1: Pedido valido");
        Pedido pedido1 = new Pedido("Notebook Dell Inspiron", 3500.00, true);
        validacao.processar(pedido1);

        System.out.println();

        // Cenario 2: produto fora de estoque
        System.out.println(">> Cenario 2: Produto fora de estoque");
        Pedido pedido2 = new Pedido("Monitor LG 27 polegadas", 1200.00, false);
        validacao.processar(pedido2);

        System.out.println();

        // Cenario 3: valor invalido
        System.out.println(">> Cenario 3: Valor invalido");
        Pedido pedido3 = new Pedido("Teclado Mecanico", -50.00, true);
        validacao.processar(pedido3);

        System.out.println();

        // Cenario 4: produto nao informado
        System.out.println(">> Cenario 4: Produto nao informado");
        Pedido pedido4 = new Pedido("", 200.00, true);
        validacao.processar(pedido4);

        System.out.println();
        System.out.println("==========================================");
        System.out.println("   FIM DA EXECUCAO");
        System.out.println("==========================================");
    }
}
