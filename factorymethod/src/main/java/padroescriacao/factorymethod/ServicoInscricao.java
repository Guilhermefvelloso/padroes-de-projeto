package padroescriacao.factorymethod;

public class ServicoInscricao implements IServico {

    public String executar() {
        return "Inscrição realizada";
    }

    public String cancelar() {
        return "Inscrição cancelada";
    }
}