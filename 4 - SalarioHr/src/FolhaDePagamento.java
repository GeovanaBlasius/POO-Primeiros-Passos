public class FolhaDePagamento {

    private double valorHora;
    private double horasTrabalhadas;

    public FolhaDePagamento(double valorHora, double horasTrabalhadas) {
        this.valorHora = valorHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public double calcularSalarioBruto() {
        return valorHora * horasTrabalhadas;
    }

    public double calcularIR() {
        return calcularSalarioBruto() * 0.11;
    }

    public double calcularINSS() {
        return calcularSalarioBruto() * 0.08;
    }

    public double calcularSindicato() {
        return calcularSalarioBruto() * 0.05;
    }

    public double calcularTotalDescontos() {
        return calcularIR() + calcularINSS() + calcularSindicato();
    }

    public double calcularSalarioLiquido() {
        return calcularSalarioBruto() - calcularTotalDescontos();
    }
}

