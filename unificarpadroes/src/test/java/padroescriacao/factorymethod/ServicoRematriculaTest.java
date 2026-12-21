package padroescriacao.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoRematriculaTest {

    @Test
    void deveExecutarRematricula() {
        IServico servico = new ServicoRematricula();
        assertEquals("Rematrícula realizada", servico.executar());
    }

    @Test
    void deveCancelarRematricula() {
        IServico servico = new ServicoRematricula();
        assertEquals("Rematrícula cancelada", servico.cancelar());
    }
}