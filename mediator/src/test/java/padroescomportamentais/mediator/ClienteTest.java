package padroescomportamentais.mediator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void deveElogiarSuporte() {
        Cliente cliente = new Cliente();
        assertEquals("A Central de Atendimento agradece seu contato.\n" +
                        "O Suporte Técnico respondeu sua demanda conforme mensagem a seguir.\n" +
                        ">>O Suporte Técnico agradece a mensagem: Atendimento excelente",
                cliente.elogiarSuporte("Atendimento excelente"));
    }

    @Test
    void deveReclamarSuporte() {
        Cliente cliente = new Cliente();
        assertEquals("A Central de Atendimento agradece seu contato.\n" +
                        "O Suporte Técnico respondeu sua demanda conforme mensagem a seguir.\n" +
                        ">>O Suporte Técnico vai procurar resolver o problema relatado: Computador sem conexão",
                cliente.reclamarSuporte("Computador sem conexão"));
    }

    @Test
    void deveSugerirSuporte() {
        Cliente cliente = new Cliente();
        assertEquals("A Central de Atendimento agradece seu contato.\n" +
                        "O Suporte Técnico respondeu sua demanda conforme mensagem a seguir.\n" +
                        ">>O Suporte Técnico vai analisar a sugestão: Melhorar o tempo de resposta",
                cliente.sugerirSuporte("Melhorar o tempo de resposta"));
    }

}