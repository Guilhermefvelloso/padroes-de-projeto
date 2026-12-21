package padroescriacao.singleton;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConfiguracaoSistemaTest {

    @Test
    void deveRetornarMesmaInstancia() {
        ConfiguracaoSistema configuracao1 = ConfiguracaoSistema.getInstance();
        ConfiguracaoSistema configuracao2 = ConfiguracaoSistema.getInstance();

        assertSame(configuracao1, configuracao2);
    }

    @Test
    void deveConfigurarIdioma() {
        ConfiguracaoSistema configuracao = ConfiguracaoSistema.getInstance();

        configuracao.setIdioma("Português");

        assertEquals("Português", configuracao.getIdioma());
    }

    @Test
    void deveConfigurarTema() {
        ConfiguracaoSistema configuracao = ConfiguracaoSistema.getInstance();

        configuracao.setTema("Escuro");

        assertEquals("Escuro", configuracao.getTema());
    }
}