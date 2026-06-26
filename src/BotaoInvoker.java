import java.util.ArrayList;
import java.util.List;

/**
 * Invoker: armazena e dispara comandos.
 * Nao conhece a implementacao de nenhum comando — apenas os executa.
 */
public class BotaoInvoker {
    private List<Command> historico = new ArrayList<>();

    public void executarComando(Command comando) {
        historico.add(comando);
        comando.executar();
    }

    public void exibirHistorico() {
        System.out.println("[Invoker] Historico: " + historico.size() + " acao(oes) executada(s).");
    }
}
