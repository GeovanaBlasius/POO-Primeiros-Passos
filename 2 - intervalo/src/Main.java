import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int num1 = scanner.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = scanner.nextInt();

        IntervaloNumerico intervalo = new IntervaloNumerico(num1, num2);

        intervalo.mostrarIntervalo();

        scanner.close();
    }
}
