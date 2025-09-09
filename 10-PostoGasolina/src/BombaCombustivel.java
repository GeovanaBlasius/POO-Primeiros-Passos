public class BombaCombustivel {
    private String tipoCombustivel;
    private double valorLitro;
    private double quantidadeCombustivel;

    public BombaCombustivel(String tipo, double valor, double quantidade) {
        this.tipoCombustivel = tipo;
        this.valorLitro = valor;
        this.quantidadeCombustivel = quantidade;
    }

    public void abastecerPorValor(double valor) {
        double litros = valor / valorLitro;
        if (litros <= quantidadeCombustivel) {
            quantidadeCombustivel -= litros;
            System.out.println("Abastecido " + litros + " litros de " + tipoCombustivel);
        } else {
            System.out.println("Quantidade insuficiente na bomba!");
        }
    }

    public void abastecerPorLitro(double litros) {
        if (litros <= quantidadeCombustivel) {
            double valorTotal = litros * valorLitro;
            quantidadeCombustivel -= litros;
            System.out.println("O valor a ser pago é R$ " + valorTotal);
        } else {
            System.out.println("Quantidade insuficiente na bomba!");
        }
    }

    public void alterarValor(double novoValor) {
        valorLitro = novoValor;
    }

    public void alterarCombustivel(String novoTipo) {
        tipoCombustivel = novoTipo;
    }

    public void alterarQuantidade(double novaQuantidade) {
        quantidadeCombustivel = novaQuantidade;
    }

    public void mostrarStatus() {
        System.out.println("\n--- Status da Bomba ---");
        System.out.println("Tipo: " + tipoCombustivel);
        System.out.println("Valor do litro: R$ " + valorLitro);
        System.out.println("Quantidade disponível: " + quantidadeCombustivel + " litros");
    }
}
