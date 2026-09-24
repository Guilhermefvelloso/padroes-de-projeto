package padroesestruturais.decorator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlanoTest {

    @Test
    void deveRetornarValorPlano() {
        Plano plano = new PlanoBasico(800.0f);

        assertEquals(800.0f, plano.getValor(), 0.01f);
    }

    @Test
    void deveRetornarValorPlanoComSuportePremium() {
        Plano plano = new SuportePremium(new PlanoBasico(800.0f));

        assertEquals(896.0f, plano.getValor(), 0.01f);
    }

    @Test
    void deveRetornarValorPlanoComArmazenamentoExtra() {
        Plano plano = new ArmazenamentoExtra(new PlanoBasico(800.0f));

        assertEquals(856.0f, plano.getValor(), 0.01f);
    }

    @Test
    void deveRetornarValorPlanoComRelatoriosAvancados() {
        Plano plano = new RelatoriosAvancados(new PlanoBasico(800.0f));

        assertEquals(944.0f, plano.getValor(), 0.01f);
    }

    @Test
    void deveRetornarValorPlanoComSuporteMaisRelatorios() {
        Plano plano = new SuportePremium(
                new RelatoriosAvancados(
                        new PlanoBasico(800.0f)));

        assertEquals(1057.28f, plano.getValor(), 0.01f);
    }

    @Test
    void deveRetornarValorPlanoComSuporteMaisArmazenamento() {
        Plano plano = new SuportePremium(
                new ArmazenamentoExtra(
                        new PlanoBasico(800.0f)));

        assertEquals(958.72f, plano.getValor(), 0.01f);
    }

    @Test
    void deveRetornarValorPlanoComArmazenamentoMaisRelatorios() {
        Plano plano = new ArmazenamentoExtra(
                new RelatoriosAvancados(
                        new PlanoBasico(800.0f)));

        assertEquals(1010.08f, plano.getValor(), 0.01f);
    }

    @Test
    void deveRetornarValorPlanoComTodosAdicionais() {
        Plano plano = new SuportePremium(
                new RelatoriosAvancados(
                        new ArmazenamentoExtra(
                                new PlanoBasico(800.0f))));

        assertEquals(1131.29f, plano.getValor(), 0.01f);
    }

    @Test
    void deveRetornarDescricaoPlano() {
        Plano plano = new PlanoBasico();

        assertEquals("Plano Básico", plano.getDescricao());
    }

    @Test
    void deveRetornarDescricaoPlanoComSuporte() {
        Plano plano = new SuportePremium(new PlanoBasico());

        assertEquals("Plano Básico + Suporte Premium", plano.getDescricao());
    }

    @Test
    void deveRetornarDescricaoPlanoComArmazenamento() {
        Plano plano = new ArmazenamentoExtra(new PlanoBasico());

        assertEquals("Plano Básico + Armazenamento Extra", plano.getDescricao());
    }

    @Test
    void deveRetornarDescricaoPlanoComRelatorios() {
        Plano plano = new RelatoriosAvancados(new PlanoBasico());

        assertEquals("Plano Básico + Relatórios Avançados", plano.getDescricao());
    }

    @Test
    void deveRetornarDescricaoPlanoComSuporteMaisRelatorios() {
        Plano plano = new SuportePremium(
                new RelatoriosAvancados(
                        new PlanoBasico()));

        assertEquals(
                "Plano Básico + Relatórios Avançados + Suporte Premium",
                plano.getDescricao());
    }

    @Test
    void deveRetornarDescricaoPlanoComSuporteMaisArmazenamento() {
        Plano plano = new SuportePremium(
                new ArmazenamentoExtra(
                        new PlanoBasico()));

        assertEquals(
                "Plano Básico + Armazenamento Extra + Suporte Premium",
                plano.getDescricao());
    }

    @Test
    void deveRetornarDescricaoPlanoComArmazenamentoMaisRelatorios() {
        Plano plano = new ArmazenamentoExtra(
                new RelatoriosAvancados(
                        new PlanoBasico()));

        assertEquals(
                "Plano Básico + Relatórios Avançados + Armazenamento Extra",
                plano.getDescricao());
    }

    @Test
    void deveRetornarDescricaoPlanoComTodosAdicionais() {
        Plano plano = new SuportePremium(
                new RelatoriosAvancados(
                        new ArmazenamentoExtra(
                                new PlanoBasico())));

        assertEquals(
                "Plano Básico + Armazenamento Extra + Relatórios Avançados + Suporte Premium",
                plano.getDescricao());
    }
}