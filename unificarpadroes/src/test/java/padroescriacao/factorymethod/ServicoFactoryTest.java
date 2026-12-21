package padroescriacao.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoFactoryTest {

    @Test
    void deveCriarServicoInscricao() {
        IServico servico = ServicoFactory.obterServico("Inscricao");
        assertNotNull(servico);
    }

    @Test
    void deveCriarServicoRematricula() {
        IServico servico = ServicoFactory.obterServico("Rematricula");
        assertNotNull(servico);
    }

    @Test
    void deveCriarServicoTransferencia() {
        IServico servico = ServicoFactory.obterServico("Transferencia");
        assertNotNull(servico);
    }

    @Test
    void deveCriarServicoCancelamento() {
        IServico servico = ServicoFactory.obterServico("Cancelamento");
        assertNotNull(servico);
    }

    @Test
    void deveRetornarErroParaServicoInexistente() {
        assertThrows(IllegalArgumentException.class, () ->
                ServicoFactory.obterServico("Inexistente"));
    }
}