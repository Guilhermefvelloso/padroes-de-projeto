package padroescriacao.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoCancelamentoTest {

    @Test
    void deveExecutarCancelamento() {
        IServico servico = ServicoFactory.criarServico("Cancelamento");
        assertEquals("Cancelamento realizado", servico.executar());
    }

    @Test
    void deveCancelarCancelamento() {
        IServico servico = ServicoFactory.criarServico("Cancelamento");
        assertEquals("Cancelamento desfeito", servico.cancelar());
    }

}