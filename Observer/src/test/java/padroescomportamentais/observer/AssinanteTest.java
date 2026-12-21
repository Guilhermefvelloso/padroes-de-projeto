package padroescomportamentais.observer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AssinanteTest {

    @Test
    void deveNotificarUmAssinante() {
        Canal canal = new Canal(2026, "Tecnologia", "Tech News");
        Assinante assinante = new Assinante("Carlos");

        assinante.assinar(canal);
        canal.publicarConteudo();

        assertEquals(
                "Carlos, novo conteúdo disponível no Canal{ano=2026, categoria='Tecnologia', nomeCanal='Tech News'}",
                assinante.getUltimaNotificacao()
        );
    }

    @Test
    void deveNotificarAssinantes() {
        Canal canal = new Canal(2026, "Tecnologia", "Tech News");

        Assinante assinante1 = new Assinante("Carlos");
        Assinante assinante2 = new Assinante("Marcos");

        assinante1.assinar(canal);
        assinante2.assinar(canal);

        canal.publicarConteudo();

        assertEquals(
                "Carlos, novo conteúdo disponível no Canal{ano=2026, categoria='Tecnologia', nomeCanal='Tech News'}",
                assinante1.getUltimaNotificacao()
        );

        assertEquals(
                "Marcos, novo conteúdo disponível no Canal{ano=2026, categoria='Tecnologia', nomeCanal='Tech News'}",
                assinante2.getUltimaNotificacao()
        );
    }

    @Test
    void naoDeveNotificarAssinante() {
        Canal canal = new Canal(2026, "Tecnologia", "Tech News");
        Assinante assinante = new Assinante("Carlos");

        canal.publicarConteudo();

        assertEquals(null, assinante.getUltimaNotificacao());
    }

    @Test
    void deveNotificarSomenteAssinanteDoCanal() {
        Canal canalA = new Canal(2026, "Tecnologia", "Tech News");
        Canal canalB = new Canal(2026, "Games", "Game News");

        Assinante assinante1 = new Assinante("Carlos");
        Assinante assinante2 = new Assinante("Marcos");

        assinante1.assinar(canalA);
        assinante2.assinar(canalB);

        canalA.publicarConteudo();

        assertEquals(
                "Carlos, novo conteúdo disponível no Canal{ano=2026, categoria='Tecnologia', nomeCanal='Tech News'}",
                assinante1.getUltimaNotificacao()
        );

        assertEquals(null, assinante2.getUltimaNotificacao());
    }
}