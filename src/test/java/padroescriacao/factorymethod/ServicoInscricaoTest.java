package padroescriacao.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoInscricaoTest {

    @Test
    void deveExecutarInscricao() {
        IServico servico = new ServicoInscricao();
        assertEquals("Inscrição realizada", servico.executar());
    }

    @Test
    void deveCancelarInscricao() {
        IServico servico = new ServicoInscricao();
        assertEquals("Inscrição cancelada", servico.cancelar());
    }
}