import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quanto você ganha por hora: ");
        double valorHora = sc.nextDouble();

        System.out.print("Horas trabalhadas no mês: ");
        double horasTrabalhadas = sc.nextDouble();

        FolhaDePagamento folha = new FolhaDePagamento(valorHora, horasTrabalhadas);

        System.out.println("\nSalário Bruto: R$ " + folha.calcularSalarioBruto());
        System.out.println("IR (11%): R$ " + folha.calcularIR());
        System.out.println("INSS (8%): R$ " + folha.calcularINSS());
        System.out.println("Sindicato (5%): R$ " + folha.calcularSindicato());
        System.out.println("Salário Líquido: R$ " + folha.calcularSalarioLiquido());
    }
}