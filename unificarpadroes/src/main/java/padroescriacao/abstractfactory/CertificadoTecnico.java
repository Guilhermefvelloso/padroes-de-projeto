package padroescriacao.abstractfactory;

public class CertificadoTecnico implements Certificado {

    @Override
    public String emitir() {
        return "Certificado de Curso Técnico";
    }
}