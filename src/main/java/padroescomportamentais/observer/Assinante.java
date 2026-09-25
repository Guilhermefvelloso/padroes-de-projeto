package padroescomportamentais.observer;

import java.util.Observable;
import java.util.Observer;

public class Assinante implements Observer {

    private String nome;
    private String ultimaNotificacao;

    public Assinante(String nome) {
        this.nome = nome;
    }

    public String getUltimaNotificacao() {
        return this.ultimaNotificacao;
    }

    public void assinar(Canal canal) {
        canal.addObserver(this);
    }

    @Override
    public void update(Observable canal, Object arg) {
        this.ultimaNotificacao =
                this.nome + ", novo conteúdo disponível no " + canal.toString();
    }
}