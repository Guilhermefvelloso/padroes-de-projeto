package padroescriacao.factorymethod;

public class ServicoRematricula implements IServico {

    public String executar() {
        return "Rematrícula realizada";
    }

    public String cancelar() {
        return "Rematrícula cancelada";
    }
}