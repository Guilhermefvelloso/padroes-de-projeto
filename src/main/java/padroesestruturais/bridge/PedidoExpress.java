package padroesestruturais.bridge;

public class PedidoExpress extends Pedido {

    public PedidoExpress(float valor) {
        super(valor);
    }

    public float calcularTotal() {
        return this.valor * 1.10f * (1 + this.formaPagamento.percentualTaxa());
    }
}