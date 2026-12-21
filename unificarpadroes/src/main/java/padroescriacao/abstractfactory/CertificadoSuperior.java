package padroescriacao.abstractfactory;

public class CertificadoSuperior implements Certificado {

    @Override
    public String emitir() {
        return "Certificado de Curso Superior";
    }
}