package Logica;

import java.util.ArrayList;
import java.util.List;

public class Arrays {
    public static void main(String[] args) {

        double[] salarios = new double[5];
        salarios[3] = 500;
        salarios[2] = 200;
        salarios[0] = 120;
        salarios[1] = 100;
        salarios[4] = 90;


        for(double salario: salarios){
            System.out.println(salario);

            System.out.println("___________________");

            salarios[3] = 233.00;
            System.out.println(salarios[3]);
        }

    }
}
