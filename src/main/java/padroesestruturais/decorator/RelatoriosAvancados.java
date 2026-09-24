package padroesestruturais.decorator;

public class RelatoriosAvancados extends PlanoDecorator {

    public RelatoriosAvancados(Plano plano) {
        super(plano);
    }

    public float getPercentualAcrescimo() {
        return 18.0f;
    }

    public String getNomeAdicional() {
        return "Relatórios Avançados";
    }
}