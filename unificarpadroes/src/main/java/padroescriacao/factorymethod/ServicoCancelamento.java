package padroescriacao.factorymethod;

public class ServicoCancelamento implements IServico {

    public String executar() {
        return "Cancelamento realizado";
    }

    public String cancelar() {
        return "Cancelamento cancelado";
    }
}