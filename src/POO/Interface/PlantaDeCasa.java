package POO.Interface;

public class PlantaDeCasa implements Construcao{

    public static void main(String[] args) {


    }

    @Override
    public void construir() {

    }

    @Override
    public void pintar(String cor) {
        System.out.println("Pintar a casa com a cor" + cor);
    }

    @Override
    public int calcularCusto(int custometro) {
        return 0;
    }
}
