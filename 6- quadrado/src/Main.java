
public class Main {
    public static void main(String[] args) {

        Quadrado q = new Quadrado(5);

        System.out.println("Lado do quadrado: " + q.retornarLado());
        System.out.println("Área: " + q.calcularArea());

        q.mudarLado(10);
        System.out.println("\nNovo lado do quadrado: " + q.retornarLado());
        System.out.println("Nova área: " + q.calcularArea());
    }
}
