package padroesestruturais.bridge;

public class Boleto implements FormaPagamento {

    public float percentualTaxa() {
        return 0.02f;
    }
}