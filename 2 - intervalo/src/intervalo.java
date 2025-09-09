import java.util.Scanner;

class IntervaloNumerico {

    private int inicio;
    private int fim;

    public IntervaloNumerico(int inicio, int fim) {
        if (inicio > fim) {
            System.out.println("Aviso: os valores foram fornecidos em ordem inversa. Invertendo os valores...");

            int temp = inicio;
            inicio = fim;
            fim = temp;
        }
        this.inicio = inicio;
        this.fim = fim;
    }

    public void mostrarIntervalo() {
        if (inicio == fim || fim - inicio == 1) {
            System.out.println("Não há números no intervalo entre " + inicio + " e " + fim + ".");
            return;
        }

        System.out.println("Números no intervalo entre " + inicio + " e " + fim + ":");
        for (int i = inicio + 1; i < fim; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}

