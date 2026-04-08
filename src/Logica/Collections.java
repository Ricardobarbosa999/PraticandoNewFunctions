package Logica;

import java.util.ArrayList;
import java.util.List;

public class Collections {
    public static void main(String[] args) {

        List<String> listaDeCompras = new ArrayList<>();
        listaDeCompras.add("Maça");
        listaDeCompras.add("Sabonete");
        listaDeCompras.add("Arroz");

    listaDeCompras.add(1, "Chocolate");

        for(String item: listaDeCompras){
            System.out.println(item);

        }
        String item = listaDeCompras.get(2);
        System.out.println("Na posição 3 eu tenho: " + item);

        listaDeCompras.remove("Maça");

        for(String item2: listaDeCompras){
            System.out.println(item2);

        }
        boolean eVazia = listaDeCompras.isEmpty();

        int tamanho = listaDeCompras.size();

        boolean contem = listaDeCompras.contains("Feijão");

        System.out.println("A lista está vazia?: " + eVazia + "\n" + "Qual o tamanho da lista? "
                            + tamanho + "\n" + "A lista contem Arroz? " + contem);

        /*listaDeCompras.clear();
        System.out.println("A lista está vazia? " + listaDeCompras.isEmpty());*/

        listaDeCompras.forEach(produto -> System.out.println(produto));

    }
}
