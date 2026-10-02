package padroescriacao.state;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    private Pedido pedido;

    @BeforeEach
    void setUp() {
        pedido = new Pedido();
    }

    @Test
    void deveIniciarComoPendente() {
        assertEquals("Pendente", pedido.getNomeEstado());
    }

    @Test
    void deveProcessarPedidoPendente() {
        assertTrue(pedido.processar());
        assertEquals("Processando", pedido.getNomeEstado());
    }

    @Test
    void deveCancelarPedidoPendente() {
        assertTrue(pedido.cancelar());
        assertEquals("Cancelado", pedido.getNomeEstado());
    }

    @Test
    void naoDeveEnviarPedidoPendente() {
        assertFalse(pedido.enviar());
        assertEquals("Pendente", pedido.getNomeEstado());
    }

    @Test
    void deveEnviarPedidoProcessando() {
        pedido.processar();

        assertTrue(pedido.enviar());
        assertEquals("Enviado", pedido.getNomeEstado());
    }

    @Test
    void deveCancelarPedidoProcessando() {
        pedido.processar();

        assertTrue(pedido.cancelar());
        assertEquals("Cancelado", pedido.getNomeEstado());
    }

    @Test
    void deveEntregarPedidoEnviado() {
        pedido.processar();
        pedido.enviar();

        assertTrue(pedido.entregar());
        assertEquals("Entregue", pedido.getNomeEstado());
    }

    @Test
    void deveDevolverPedidoEnviado() {
        pedido.processar();
        pedido.enviar();

        assertTrue(pedido.devolver());
        assertEquals("Devolvido", pedido.getNomeEstado());
    }

    @Test
    void naoDeveCancelarPedidoEnviado() {
        pedido.processar();
        pedido.enviar();

        assertFalse(pedido.cancelar());
        assertEquals("Enviado", pedido.getNomeEstado());
    }

    @Test
    void naoDeveAlterarPedidoEntregue() {
        pedido.processar();
        pedido.enviar();
        pedido.entregar();

        assertFalse(pedido.processar());
        assertFalse(pedido.enviar());
        assertFalse(pedido.entregar());
        assertFalse(pedido.cancelar());
        assertFalse(pedido.devolver());

        assertEquals("Entregue", pedido.getNomeEstado());
    }

    @Test
    void naoDeveAlterarPedidoCancelado() {
        pedido.cancelar();

        assertFalse(pedido.processar());
        assertFalse(pedido.enviar());
        assertFalse(pedido.entregar());
        assertFalse(pedido.cancelar());
        assertFalse(pedido.devolver());

        assertEquals("Cancelado", pedido.getNomeEstado());
    }

    @Test
    void naoDeveAlterarPedidoDevolvido() {
        pedido.processar();
        pedido.enviar();
        pedido.devolver();

        assertFalse(pedido.processar());
        assertFalse(pedido.enviar());
        assertFalse(pedido.entregar());
        assertFalse(pedido.cancelar());
        assertFalse(pedido.devolver());

        assertEquals("Devolvido", pedido.getNomeEstado());
    }
}