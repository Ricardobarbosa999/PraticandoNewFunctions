package Logica;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListComLambda {

    public static void main(String[] args) {
        //Popular arraylist - seria iniciar com as informações e usar lambda para exibir a primeira linha na linha 22.
        // Usar Lambda para rescrever o FOR.
        List<Double> salarios01 = Arrays.asList(100.0, 120.0, 150.0, 180.0, 400.00, 500.00);

        salarios01.forEach(System.out::println); // Metodos por refêrencia

        //Atualizando valor
        salarios01.set(3, 240.0);

        System.out.println("Valor atualizado na posição 3:");
        System.out.println(salarios01.get(3));

        System.out.println("---------------------------------------");

        System.out.println("A Lista atualizada é: ");
        salarios01.forEach(salario -> System.out.println(salario));
    }
}

