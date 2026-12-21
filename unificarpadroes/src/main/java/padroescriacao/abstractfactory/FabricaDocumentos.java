package padroescriacao.abstractfactory;

public interface FabricaDocumentos {

    Certificado criarCertificado();

    Boletim criarBoletim();
}