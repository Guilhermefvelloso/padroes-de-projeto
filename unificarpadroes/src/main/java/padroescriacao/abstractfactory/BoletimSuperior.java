package padroescriacao.abstractfactory;

public class BoletimSuperior implements Boletim {

    @Override
    public String emitir() {
        return "Boletim do Curso Superior";
    }
}