package padroesestruturais.bridge;

public abstract class Pedido {

    protected FormaPagamento formaPagamento;
    protected float valor;

    public Pedido(float valor) {
        this.valor = valor;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public void setValor(float valor) {
        this.valor = valor;
    }

    public abstract float calcularTotal();
}