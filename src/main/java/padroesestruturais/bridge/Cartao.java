package padroesestruturais.bridge;

public class Cartao implements FormaPagamento {

    public float percentualTaxa() {
        return 0.05f;
    }
}