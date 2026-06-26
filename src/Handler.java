/**
 * Handler abstrato: define a interface da cadeia e
 * mantém referencia ao proximo handler.
 */
public abstract class Handler {
    protected Handler proximo;

    public void setProximo(Handler proximo) {
        this.proximo = proximo;
    }

    public abstract void processar(Pedido pedido);
}
