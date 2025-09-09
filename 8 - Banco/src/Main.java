import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria(12345, "Ana", 100);

        conta.mostrarDados();
        conta.alterarNome("Ana Silva");
        conta.depositar(50);
        conta.sacar(30);
        conta.mostrarDados();
    }
}
