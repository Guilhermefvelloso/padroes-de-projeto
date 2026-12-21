package padroescriacao.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoTransferenciaTest {

    @Test
    void deveExecutarTransferencia() {
        IServico servico = ServicoFactory.criarServico("Transferencia");
        assertEquals("Transferência realizada", servico.executar());
    }

    @Test
    void deveCancelarTransferencia() {
        IServico servico = ServicoFactory.criarServico("Transferencia");
        assertEquals("Transferência cancelada", servico.cancelar());
    }

}