package padroesestruturais.bridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoComumTest {

    @Test
    void deveRetornarTotalPedidoComumComPix() {
        FormaPagamento formaPagamento = new Pix();
        PedidoComum pedido = new PedidoComum(1000.0f);
        pedido.setFormaPagamento(formaPagamento);

        assertEquals(1000.0f, pedido.calcularTotal(), 0.01f);
    }

    @Test
    void deveRetornarTotalPedidoComumComCartao() {
        FormaPagamento formaPagamento = new Cartao();
        PedidoComum pedido = new PedidoComum(1000.0f);
        pedido.setFormaPagamento(formaPagamento);

        assertEquals(1050.0f, pedido.calcularTotal(), 0.01f);
    }

    @Test
    void deveRetornarTotalPedidoComumComBoleto() {
        FormaPagamento formaPagamento = new Boleto();
        PedidoComum pedido = new PedidoComum(1000.0f);
        pedido.setFormaPagamento(formaPagamento);

        assertEquals(1020.0f, pedido.calcularTotal(), 0.01f);
    }

    @Test
    void deveRetornarTotalPedidoComumComTransferencia() {
        FormaPagamento formaPagamento = new Transferencia();
        PedidoComum pedido = new PedidoComum(1000.0f);
        pedido.setFormaPagamento(formaPagamento);

        assertEquals(1010.0f, pedido.calcularTotal(), 0.01f);
    }

    @Test
    void deveRetornarTotalPedidoComumComDinheiro() {
        FormaPagamento formaPagamento = new Dinheiro();
        PedidoComum pedido = new PedidoComum(1000.0f);
        pedido.setFormaPagamento(formaPagamento);

        assertEquals(970.0f, pedido.calcularTotal(), 0.01f);
    }
}