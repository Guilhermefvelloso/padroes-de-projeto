package padroescomportamentais.mediator;

public class SuporteTecnico implements Setor {

    private static SuporteTecnico instancia = new SuporteTecnico();

    private SuporteTecnico() {}

    public static SuporteTecnico getInstancia() {
        return instancia;
    }

    public String receberReclamacao(String mensagem) {
        return "O Suporte Técnico vai procurar resolver o problema relatado: " + mensagem;
    }

    public String receberElogio(String mensagem) {
        return "O Suporte Técnico agradece a mensagem: " + mensagem;
    }

    public String receberSugestao(String mensagem) {
        return "O Suporte Técnico vai analisar a sugestão: " + mensagem;
    }

}