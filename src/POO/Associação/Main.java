package POO.Associação;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Carro fusca = new Carro(1300);

        fusca.mostrarCilindradas();

        Funcionario joao = new Funcionario("João");
        Funcionario maria = new Funcionario("Maria");
        Funcionario mateus = new Funcionario("Mateus");
        List<Funcionario> listaDefuncionarios = new ArrayList<>();
        listaDefuncionarios.add(joao);
        listaDefuncionarios.add(maria);
        listaDefuncionarios.add(mateus);


        Departamento ti = new Departamento("TI", listaDefuncionarios);

        ti.mostrarFuncionarios();
    }
}
