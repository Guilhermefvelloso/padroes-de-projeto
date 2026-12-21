package padroescriacao.abstractfactory;

public class BoletimTecnico implements Boletim {

    @Override
    public String emitir() {
        return "Boletim do Curso Técnico";
    }
}