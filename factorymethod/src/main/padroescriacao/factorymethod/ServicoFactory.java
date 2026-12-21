package padroescriacao.factorymethod;

public class ServicoFactory {

    public static IServico criarServico(String tipo) {
        Class classe = null;
        Object objeto = null;

        try {
            classe = Class.forName(
                    "padroescriacao.factorymethod.Servico" + tipo
            );
            objeto = classe.newInstance();
        } catch (Exception ex) {
            throw new IllegalArgumentException("Serviço não encontrado");
        }

        if (!(objeto instanceof IServico)) {
            throw new IllegalArgumentException("Serviço incompatível");
        }

        return (IServico) objeto;
    }
}