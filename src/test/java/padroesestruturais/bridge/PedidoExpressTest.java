package padroesestruturais.bridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoExpressTest {

    @Test
    void deveRetornarTotalPedidoExpressComPix() {
        FormaPagamento formaPagamento = new Pix();
        PedidoExpress pedido = new PedidoExpress(1000.0f);
        pedido.setFormaPagamento(formaPagamento);

        assertEquals(1100.0f, pedido.calcularTotal(), 0.01f);
    }

    @Test
    void deveRetornarTotalPedidoExpressComCartao() {
        FormaPagamento formaPagamento = new Cartao();
        PedidoExpress pedido = new PedidoExpress(1000.0f);
        pedido.setFormaPagamento(formaPagamento);

        assertEquals(1155.0f, pedido.calcularTotal(), 0.01f);
    }

    @Test
    void deveRetornarTotalPedidoExpressComBoleto() {
        FormaPagamento formaPagamento = new Boleto();
        PedidoExpress pedido = new PedidoExpress(1000.0f);
        pedido.setFormaPagamento(formaPagamento);

        assertEquals(1122.0f, pedido.calcularTotal(), 0.01f);
    }

    @Test
    void deveRetornarTotalPedidoExpressComTransferencia() {
        FormaPagamento formaPagamento = new Transferencia();
        PedidoExpress pedido = new PedidoExpress(1000.0f);
        pedido.setFormaPagamento(formaPagamento);

        assertEquals(1111.0f, pedido.calcularTotal(), 0.01f);
    }

    @Test
    void deveRetornarTotalPedidoExpressComDinheiro() {
        FormaPagamento formaPagamento = new Dinheiro();
        PedidoExpress pedido = new PedidoExpress(1000.0f);
        pedido.setFormaPagamento(formaPagamento);

        assertEquals(1067.0f, pedido.calcularTotal(), 0.01f);
    }
}