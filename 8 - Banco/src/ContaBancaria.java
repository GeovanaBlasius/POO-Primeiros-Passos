public class ContaBancaria {

    private int numeroConta;
    private String nome;
    private double saldo;

    public ContaBancaria(int numeroConta, String nome, double saldoInicial) {
        this.numeroConta = numeroConta;
        this.nome = nome;
        if (saldoInicial >= 0) saldo = saldoInicial;
        else saldo = 0;
    }

    public void alterarNome(String novoNome) {
        if (novoNome != null && !novoNome.isEmpty()) nome = novoNome;
        else System.out.println("Nome inválido!");
    }

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
        else System.out.println("Valor inválido!");
    }

    public void sacar(double valor) {
        if (valor > 0) {
            if (valor <= saldo) saldo -= valor;
            else System.out.println("Saldo insuficiente!");
        } else {
            System.out.println("Valor inválido!");
        }
    }

    public void mostrarDados() {
        System.out.println("Conta: " + numeroConta);
        System.out.println("Nome: " + nome);
        System.out.println("Saldo: R$ " + saldo);
    }
}
