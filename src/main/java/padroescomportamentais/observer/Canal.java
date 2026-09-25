package padroescomportamentais.observer;

import java.util.Observable;

public class Canal extends Observable {

    private Integer ano;
    private String categoria;
    private String nomeCanal;

    public Canal(Integer ano, String categoria, String nomeCanal) {
        this.ano = ano;
        this.categoria = categoria;
        this.nomeCanal = nomeCanal;
    }

    public void publicarConteudo() {
        setChanged();
        notifyObservers();
    }

    @Override
    public String toString() {
        return "Canal{" +
                "ano=" + ano +
                ", categoria='" + categoria + '\'' +
                ", nomeCanal='" + nomeCanal + '\'' +
                '}';
    }
}