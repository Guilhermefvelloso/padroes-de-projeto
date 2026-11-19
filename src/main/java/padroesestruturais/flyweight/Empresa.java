package padroesestruturais.flyweight;

import java.util.ArrayList;
import java.util.List;

public class Empresa {

    private List<Funcionario> funcionarios = new ArrayList<>();

    public void cadastrar(String nomeFuncionario, String nomeDepartamento, String setor) {
        Departamento departamento = DepartamentoFactory.getDepartamento(nomeDepartamento, setor);
        Funcionario funcionario = new Funcionario(nomeFuncionario, departamento);
        funcionarios.add(funcionario);
    }

    public List<String> obterFuncionarios() {
        List<String> saida = new ArrayList<String>();
        for (Funcionario funcionario : this.funcionarios) {
            saida.add(funcionario.obterFuncionario());
        }
        return saida;
    }

}
