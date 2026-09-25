package padroescriacao.abstractfactory;

public class FabricaSuperior implements FabricaDocumentos {

    @Override
    public Certificado criarCertificado() {
        return new CertificadoSuperior();
    }

    @Override
    public Boletim criarBoletim() {
        return new BoletimSuperior();
    }
}