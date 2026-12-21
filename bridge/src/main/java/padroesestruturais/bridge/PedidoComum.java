package padroesestruturais.bridge;

public class PedidoComum extends Pedido {

    public PedidoComum(float valor) {
        super(valor);
    }

    public float calcularTotal() {
        return this.valor * (1 + this.formaPagamento.percentualTaxa());
    }
}