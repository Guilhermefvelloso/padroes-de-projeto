package padroescriacao.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoCancelamentoTest {

    @Test
    void deveExecutarCancelamento() {
        IServico servico = new ServicoCancelamento();
        assertEquals("Cancelamento realizado", servico.executar());
    }

    @Test
    void deveCancelarCancelamento() {
        IServico servico = new ServicoCancelamento();
        assertEquals("Cancelamento cancelado", servico.cancelar());
    }
}