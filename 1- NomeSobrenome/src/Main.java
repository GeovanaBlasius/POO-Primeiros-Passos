import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite seu sobrenome: ");
        String sobrenome = scanner.nextLine();

        pessoa pessoa = new pessoa(nome, sobrenome);
        
        System.out.println("Seu nome completo é: " + pessoa.getNomeCompleto());

        scanner.close();
    }
}