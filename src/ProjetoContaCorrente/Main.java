package ProjetoContaCorrente;

public class Main {
    public static void main(String[] args) {

        ContaCorrente contaCaio = new ContaCorrente("123", "Caio Reis");
        ContaCorrente contaFernanda = new ContaCorrente("456", "Fernanda Reis");

        contaCaio.depositar(100);
        contaFernanda.depositar(100);

        System.out.println("====================");

        contaFernanda.verSaldo();
        contaCaio.verSaldo();

        System.out.println("====================");

        contaCaio.transferir(50, contaFernanda);

        System.out.println("====================");

        contaFernanda.verSaldo();
        contaCaio.verSaldo();

        System.out.println("====================");





    }
}
