package POO.Polimorfismo;

public class Main {
    public static void main(String[] args) {
        int sabaoPo = 1;
        int mamao = 2;
        double sabonete = 2.50;
        double arroz = 5.50;
        Integer batata = 4;
        Integer feijao = 5;


        int total = Calculadora.somar(sabaoPo, mamao);
        double totalDouble = Calculadora.somar(sabonete, arroz);
        Integer totalInteger = Calculadora.somar(batata,feijao);

        Carro fusca = new Carro();
        fusca.mover();
    }
}
