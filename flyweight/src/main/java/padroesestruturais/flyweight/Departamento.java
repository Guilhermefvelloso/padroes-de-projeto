package padroesestruturais.flyweight;

public class Departamento {

    private String nome;
    private String setor;

    public Departamento(String nome, String setor) {
        this.nome = nome;
        this.setor = setor;
    }

    public String getNome() {
        return nome;
    }

    public String getSetor() {
        return setor;
    }
}
