package padroescriacao.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoTransferenciaTest {

    @Test
    void deveExecutarTransferencia() {
        IServico servico = new ServicoTransferencia();
        assertEquals("Transferência realizada", servico.executar());
    }

    @Test
    void deveCancelarTransferencia() {
        IServico servico = new ServicoTransferencia();
        assertEquals("Transferência cancelada", servico.cancelar());
    }
}