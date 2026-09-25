package padroescriacao.abstractfactory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EstudanteTest {

    @Test
    void deveEmitirBoletimTecnico() {
        FabricaDocumentos fabrica = new FabricaTecnico();
        Estudante estudante = new Estudante(fabrica);

        assertEquals(
                "Boletim do Curso Técnico",
                estudante.emitirBoletim()
        );
    }

    @Test
    void deveEmitirBoletimSuperior() {
        FabricaDocumentos fabrica = new FabricaSuperior();
        Estudante estudante = new Estudante(fabrica);

        assertEquals(
                "Boletim do Curso Superior",
                estudante.emitirBoletim()
        );
    }

    @Test
    void deveEmitirCertificadoTecnico() {
        FabricaDocumentos fabrica = new FabricaTecnico();
        Estudante estudante = new Estudante(fabrica);

        assertEquals(
                "Certificado de Curso Técnico",
                estudante.emitirCertificado()
        );
    }

    @Test
    void deveEmitirCertificadoSuperior() {
        FabricaDocumentos fabrica = new FabricaSuperior();
        Estudante estudante = new Estudante(fabrica);

        assertEquals(
                "Certificado de Curso Superior",
                estudante.emitirCertificado()
        );
    }
}