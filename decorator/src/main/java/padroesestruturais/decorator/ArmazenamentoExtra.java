package padroesestruturais.decorator;

public class ArmazenamentoExtra extends PlanoDecorator {

    public ArmazenamentoExtra(Plano plano) {
        super(plano);
    }

    public float getPercentualAcrescimo() {
        return 7.0f;
    }

    public String getNomeAdicional() {
        return "Armazenamento Extra";
    }
}