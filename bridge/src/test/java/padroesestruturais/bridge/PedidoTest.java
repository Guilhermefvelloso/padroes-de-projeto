package padroesestruturais.bridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    @Test
    void devePermitirAlterarFormaPagamento() {
        PedidoComum pedido = new PedidoComum(500.0f);

        pedido.setFormaPagamento(new Pix());
        assertEquals(500.0f, pedido.calcularTotal(), 0.01f);

        pedido.setFormaPagamento(new Cartao());
        assertEquals(525.0f, pedido.calcularTotal(), 0.01f);
    }

    @Test
    void devePermitirAlterarValorDoPedido() {
        PedidoComum pedido = new PedidoComum(500.0f);
        pedido.setFormaPagamento(new Pix());

        pedido.setValor(800.0f);

        assertEquals(800.0f, pedido.calcularTotal(), 0.01f);
    }
}