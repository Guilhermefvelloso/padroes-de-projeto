package padroescriacao.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoFactoryTest {

    @Test
    void deveRetornarExcecaoParaServicoInexistente() {
        try {
            IServico servico = ServicoFactory.criarServico("Historico");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Serviço não encontrado", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaServicoInvalido() {
        try {
            IServico servico = ServicoFactory.criarServico("Cancelamento");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Serviço incompatível", e.getMessage());
        }
    }
}