import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Itempedido[] cardapio = {
                new Itempedido(100, "Cachorro Quente", 1.20),
                new Itempedido(101, "Bauru Simples", 1.30),
                new Itempedido(102, "Bauru com ovo", 1.50),
                new Itempedido(103, "Hambúrguer", 1.20),
                new Itempedido(104, "Cheeseburguer", 1.30),
                new Itempedido(105, "Refrigerante", 1.00)
        };

        double totalGeral = 0;

        while (true) {
            System.out.print("Digite o código do item (0 para encerrar): ");
            int codigo = sc.nextInt();
            if (codigo == 0) break;

            System.out.print("Digite a quantidade: ");
            int quantidade = sc.nextInt();

            Itempedido itemEscolhido = null;
            for (Itempedido item : cardapio) {
                if (item.getCodigo() == codigo) {
                    itemEscolhido = item;
                    break;
                }
            }

            if (itemEscolhido != null) {
                double valor = itemEscolhido.getPreco() * quantidade;
                System.out.println("Item: " + itemEscolhido.getNome() + " | Quantidade: " + quantidade + " | Valor: R$ " + valor);
                totalGeral += valor;
            } else {
                System.out.println("Código inválido!");
            }
        }

        System.out.println("\nTotal geral do pedido: R$ " + totalGeral);
    }
}
