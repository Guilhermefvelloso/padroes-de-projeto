package padroesestruturais.flyweight;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmpresaTest {

    @Test
    void deveRetornarFuncionarios() {
        Empresa empresa = new Empresa();
        empresa.cadastrar("Carlos", "Tecnologia", "TI");
        empresa.cadastrar("Maria", "Tecnologia", "TI");
        empresa.cadastrar("Ana", "Tecnologia", "TI");
        empresa.cadastrar("Joao", "Financeiro", "Administrativo");

        List<String> saida = Arrays.asList(
                "Funcionario{nome='Carlos', departamento='Tecnologia', setor='TI'}",
                "Funcionario{nome='Maria', departamento='Tecnologia', setor='TI'}",
                "Funcionario{nome='Ana', departamento='Tecnologia', setor='TI'}",
                "Funcionario{nome='Joao', departamento='Financeiro', setor='Administrativo'}");

        assertEquals(saida, empresa.obterFuncionarios());
    }

    @Test
    void deveRetornarTotalDepartamentos() {
        Empresa empresa = new Empresa();
        empresa.cadastrar("Carlos", "Tecnologia", "TI");
        empresa.cadastrar("Maria", "Tecnologia", "TI");
        empresa.cadastrar("Ana", "Tecnologia", "TI");
        empresa.cadastrar("Joao", "Financeiro", "Administrativo");

        assertEquals(2, DepartamentoFactory.getTotalDepartamentos());
    }

}
