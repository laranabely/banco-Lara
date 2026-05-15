package model.java;

// Conta Poupança
public class ContaPoupanca extends Conta {

    // Atributos
    private static final double RENDIMENTO_MENSAL = 0.01;

    // Construtor
    public ContaPoupanca(String numero, Titular titular, double saldo) {
        super(numero, titular, saldo);
    }

    // Render
    public void render() {
        double rendimento = getSaldo() * RENDIMENTO_MENSAL;
        depositar(rendimento);
        System.out.printf("Rendimento de R$ %.2f aplicado.%n", rendimento);
    }

    @Override
    public void sacar(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor de saque não pode ser negativo.");
        }
        if (valor > getSaldo()) {
            throw new IllegalArgumentException("Saldo insuficiente.");
        }
        this.saldo -= valor;
        System.out.printf("Saque de R$ %.2f realizado com sucesso. Novo saldo: R$ %.2f%n", valor, this.saldo);
    }

}