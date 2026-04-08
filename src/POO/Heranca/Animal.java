package POO.Heranca;

public abstract sealed class Animal permits Cachorro, Galinha, Gato {

    public void comer(String alimentos) {
        System.out.println("O animal está comendo " + alimentos);
    }

    public void dormir() {
        System.out.println("O animal está dormindo");
    }

    public void beberAgua() {
        System.out.println("O animal está bebendo agua");
    }

    public void emitirSom() {
        System.out.println("O cachorro está latindo.");
    }
}