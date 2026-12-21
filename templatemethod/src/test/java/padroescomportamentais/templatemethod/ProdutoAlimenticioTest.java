package padroescomportamentais.templatemethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProdutoAlimenticioTest {

    @Test
    void deveRetornarAprovado() {
        ProdutoAlimenticio produto = new ProdutoAlimenticio();
        produto.setAvaliacao1(7.0f);
        produto.setAvaliacao2(7.0f);
        assertEquals("Aprovado", produto.verificarQualidade());
    }

    @Test
    void deveRetornarReprovado() {
        ProdutoAlimenticio produto = new ProdutoAlimenticio();
        produto.setAvaliacao1(7.0f);
        produto.setAvaliacao2(6.9f);
        assertEquals("Reprovado", produto.verificarQualidade());
    }

    @Test
    void deveRetornarInformacoes() {
        ProdutoAlimenticio produto = new ProdutoAlimenticio();
        produto.setAvaliacao1(7.0f);
        produto.setAvaliacao2(7.0f);
        produto.setNome("Arroz");
        produto.setCodigo(1);
        assertEquals("ProdutoAlimenticio{codigo=1, nome='Arroz', resultado=Aprovado}", produto.getInfo());
    }
}