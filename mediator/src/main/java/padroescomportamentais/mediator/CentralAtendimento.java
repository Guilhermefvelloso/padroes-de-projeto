package padroescomportamentais.mediator;

public class CentralAtendimento {

    private static CentralAtendimento instancia = new CentralAtendimento();

    private CentralAtendimento() {}

    public static CentralAtendimento getInstancia() {
        return instancia;
    }

    public String receberElogioSuporte(String mensagem) {
        return "A Central de Atendimento agradece seu contato.\n" +
                "O Suporte Técnico respondeu sua demanda conforme mensagem a seguir.\n" +
                ">>" + SuporteTecnico.getInstancia().receberElogio(mensagem);
    }

    public String receberReclamacaoSuporte(String mensagem) {
        return "A Central de Atendimento agradece seu contato.\n" +
                "O Suporte Técnico respondeu sua demanda conforme mensagem a seguir.\n" +
                ">>" + SuporteTecnico.getInstancia().receberReclamacao(mensagem);
    }

    public String receberSugestaoSuporte(String mensagem) {
        return "A Central de Atendimento agradece seu contato.\n" +
                "O Suporte Técnico respondeu sua demanda conforme mensagem a seguir.\n" +
                ">>" + SuporteTecnico.getInstancia().receberSugestao(mensagem);
    }

}