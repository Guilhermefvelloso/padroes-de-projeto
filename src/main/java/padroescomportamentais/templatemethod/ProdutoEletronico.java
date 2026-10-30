package padroescomportamentais.templatemethod;

public class ProdutoEletronico extends Produto {

    public String verificarQualidade() {
        if (this.calcularMedia() >= 6.0f) {
            return "Aprovado";
        }
        else {
            return "Reprovado";
        }
    }

}