package padroesestruturais.decorator;

public class SuportePremium extends PlanoDecorator {

    public SuportePremium(Plano plano) {
        super(plano);
    }

    public float getPercentualAcrescimo() {
        return 12.0f;
    }

    public String getNomeAdicional() {
        return "Suporte Premium";
    }
}