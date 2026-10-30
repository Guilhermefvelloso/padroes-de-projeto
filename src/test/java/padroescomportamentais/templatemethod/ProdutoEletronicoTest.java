package padroescomportamentais.templatemethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProdutoEletronicoTest {

    @Test
    void deveRetornarAprovado() {
        ProdutoEletronico produto = new ProdutoEletronico();
        produto.setAvaliacao1(6.0f);
        produto.setAvaliacao2(6.0f);
        assertEquals("Aprovado", produto.verificarQualidade());
    }

    @Test
    void deveRetornarReprovado() {
        ProdutoEletronico produto = new ProdutoEletronico();
        produto.setAvaliacao1(6.0f);
        produto.setAvaliacao2(5.9f);
        assertEquals("Reprovado", produto.verificarQualidade());
    }

    @Test
    void deveRetornarInformacoes() {
        ProdutoEletronico produto = new ProdutoEletronico();
        produto.setAvaliacao1(6.0f);
        produto.setAvaliacao2(5.9f);
        produto.setNome("Notebook");
        produto.setCodigo(2);
        assertEquals("Produto{codigo=2, nome='Notebook', resultado=Reprovado}", produto.getInfo());
    }
}