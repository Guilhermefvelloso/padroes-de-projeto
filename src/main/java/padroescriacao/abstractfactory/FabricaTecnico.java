package padroescriacao.abstractfactory;

public class FabricaTecnico implements FabricaDocumentos {

    @Override
    public Certificado criarCertificado() {
        return new CertificadoTecnico();
    }

    @Override
    public Boletim criarBoletim() {
        return new BoletimTecnico();
    }
}