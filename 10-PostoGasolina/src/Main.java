public class Main {
    public static void main(String[] args) {

        BombaCombustivel bomba = new BombaCombustivel("Gasolina", 5.50, 500);

        bomba.mostrarStatus();

        bomba.abastecerPorValor(55);
        bomba.abastecerPorLitro(10);

        bomba.alterarValor(6.00);
        bomba.alterarCombustivel("Álcool");
        bomba.alterarQuantidade(800);

        bomba.mostrarStatus();
    }
}
