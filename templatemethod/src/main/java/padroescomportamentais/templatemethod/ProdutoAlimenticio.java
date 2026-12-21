package padroescomportamentais.templatemethod;

public class ProdutoAlimenticio extends Produto {

    public String verificarQualidade() {
        if (this.calcularMedia() >= 7.0f) {
            return "Aprovado";
        }
        else {
            return "Reprovado";
        }
    }

    @Override
    public String getTipo() {
        return "ProdutoAlimenticio";
    }
}