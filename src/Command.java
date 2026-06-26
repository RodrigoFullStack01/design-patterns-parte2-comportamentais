/**
 * Interface que define o contrato para todos os comandos do sistema.
 * Cada acao do sistema deve implementar esta interface.
 */
public interface Command {
    void executar();
}
