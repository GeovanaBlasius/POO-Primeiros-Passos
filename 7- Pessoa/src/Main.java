import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome: ");
        String nome = sc.nextLine();
        System.out.print("Digite a idade: ");
        int idade = sc.nextInt();
        System.out.print("Digite o peso (kg): ");
        double peso = sc.nextDouble();
        System.out.print("Digite a altura (cm): ");
        double altura = sc.nextDouble();

        Pessoa p = new Pessoa(nome, idade, peso, altura);

        p.mostrarDados();

        p.envelhecer();
        p.engordar(2);
        p.emagrecer(1);
        p.crescer(1);

        System.out.println("\nDepois de mudanças:");
        p.mostrarDados();
    }
}
