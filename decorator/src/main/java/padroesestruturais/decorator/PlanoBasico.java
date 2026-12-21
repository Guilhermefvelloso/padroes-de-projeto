package padroesestruturais.decorator;

public class PlanoBasico implements Plano {

    public float valor;

    public PlanoBasico() {
    }

    public PlanoBasico(float valor) {
        this.valor = valor;
    }

    public float getValor() {
        return valor;
    }

    public String getDescricao() {
        return "Plano Básico";
    }
}