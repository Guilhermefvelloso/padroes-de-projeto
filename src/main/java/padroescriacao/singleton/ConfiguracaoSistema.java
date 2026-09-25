package padroescriacao.singleton;

public class ConfiguracaoSistema {

    private static ConfiguracaoSistema instancia = new ConfiguracaoSistema();

    private String idioma;
    private String tema;

    private ConfiguracaoSistema() {
    }

    public static ConfiguracaoSistema getInstance() {
        return instancia;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }
}