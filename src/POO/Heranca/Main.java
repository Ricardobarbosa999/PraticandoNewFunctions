package POO.Heranca;

public class Main {
    public static void main(String[] args) {

        Animal dog = new Cachorro();
        dog.emitirSom();
        dog.comer("O cachorro está bebendo");
        dog.beberAgua();
        dog.dormir();
        dog.comer("Comendo racao");

        Galinha galinha = new Galinha();
        galinha.ciscar();
        galinha.comer("Está comendo");
        galinha.beberAgua();
        galinha.dormir();

        Gato gato = new Gato();
        gato.Mia();
        gato.comer("Está comendo ração");
        gato.beberAgua();
        gato.dormir();
    }
}
