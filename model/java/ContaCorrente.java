package model.java;

// Conta Corrente
public class ContaCorrente extends Conta implements Tributavel {

    // Atributos
    private double limite;
    private static final double TAXA_SAQUE = 0.05;
    private static final double TAXA_CONTA = 0.01;


    // Construtor
    public ContaCorrente(String numero, Titular titular, double saldo, double limite) {
        super(numero, titular, saldo);
        this.limite = limite;
    }

    // Sacar com Taxa
    @Override
    public void sacar(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor de saque não pode ser negativo.");
        }
        double valorTaxa = valor * TAXA_SAQUE;
        double valorTotal = valor + valorTaxa;
        double saldoDisponivel = getSaldo() + limite;
        if (valorTotal > saldoDisponivel) {
            throw new IllegalArgumentException("Saldo insuficiente, considerando o limite e a taxa de saque.");
        }
        this.saldo -= valorTotal;
        System.out.printf("Saque de R$ %.2f realizado. Taxa: R$ %.2f. Novo saldo: R$ %.2f%n", 
                          valor, valorTaxa, this.saldo);
    }

    @Override
    public double calcularTaxa() {
        return this.saldo * TAXA_CONTA;
    }

}