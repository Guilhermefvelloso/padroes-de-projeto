package padroescriacao.abstractfactory;

public class Estudante {

    private Certificado certificado;
    private Boletim boletim;

    public Estudante(FabricaDocumentos fabrica) {
        this.certificado = fabrica.criarCertificado();
        this.boletim = fabrica.criarBoletim();
    }

    public String emitirCertificado() {
        return this.certificado.emitir();
    }

    public String emitirBoletim() {
        return this.boletim.emitir();
    }
}