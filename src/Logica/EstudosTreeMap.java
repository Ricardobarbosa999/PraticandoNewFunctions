package Logica;

import java.util.TreeMap;

public class EstudosTreeMap {

    public static void main(String[] args) {

        TreeMap<String, Double> notasAlunos = new TreeMap<>();
        notasAlunos.put("Pedro", 9.3);
        notasAlunos.put("Lucas", 9.9);
        notasAlunos.put("Maria", 6.3);

        for(String nome : notasAlunos.keySet()){
            double nota = notasAlunos.get(nome);
            System.out.println(nome + " , " + nota);
        }
        System.out.println("Primeira chave " + notasAlunos.firstKey());
        System.out.println("Ultima chave: " + notasAlunos.lastKey());


    }
}
