package POO.Encapsulamento;

public class Main {
    public static void main(String[] args) {
        ContaBancaria minhaConta = new ContaBancaria("Ricardo", 500);

        System.out.println("O titular da conta é : " + minhaConta.getTitular());
        System.out.println("O seu saldo é: "  + minhaConta.getSaldo());

        minhaConta.setTitular("Ricardo Barbosa");
        minhaConta.setSaldo(minhaConta.getSaldo() + 500);

        String titularConta = minhaConta.getTitular();
        double saldofinal = minhaConta.getSaldo();

        System.out.println("O titular da conta é : " + titularConta);
        System.out.println("O seu novo saldo é: "  + saldofinal);

        ContaBancaria contaDaMinhamae = new ContaBancaria("Maria" , 100);

        System.out.println("O seu saldo é: "  + contaDaMinhamae.getTitular());
        System.out.println("O titular da conta é : " + contaDaMinhamae.getSaldo());



    }
}
