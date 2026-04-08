package Logica;

import java.util.HashMap;
import java.util.Map;

public class HashMapEstudos {
    public static void main(String[] args) {
        HashMap<String, Double> notaAluno = new HashMap<>();
        notaAluno.put("Pedro", 9.3);
        notaAluno.put("Lucas", 9.9);
        notaAluno.put("Maria", 2.3);

        for(String nome : notaAluno.keySet()){
            double nota = notaAluno.get(nome);
            System.out.println(nome + " , " + nota);
        }

        for(Map.Entry<String, Double> nota: notaAluno.entrySet()){
            String nome = nota.getKey();
            Double valorNota = nota.getValue();
            System.out.println(nome + " , " + valorNota);
        }

        double nota = notaAluno.get("Pedro");
        System.out.println("A nota do pedro é: " + nota);

    }
}
