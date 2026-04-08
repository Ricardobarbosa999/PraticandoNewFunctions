package POO.Encapsulamento;

public class ContaBancaria {

    //Atributos privados

    private String titular;
    private double saldo;


    //Metodo construtor -- Com atributos
    public ContaBancaria(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }
    public ContaBancaria(String titular){
        this.titular = titular;
    }


    //Getter e Setter - Métodos e padrões para acessar e modificar os atributos
    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
