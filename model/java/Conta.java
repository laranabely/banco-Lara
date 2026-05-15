package model.java;

// Classe base para conta corrente e conta poupança
public abstract class Conta {

    //atributos
    private String numero;
    private Titular titular;
    protected double saldo; 
    

    //construtor
    public Conta(String numero, Titular titular, double saldo) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
    }

    //depositar
    public void depositar(double valor) {
      if (valor < 0) {
        throw new IllegalArgumentException("Valor de depósito não pode ser negativo.");
      }
      this.saldo += valor;
      System.out.printf("Depósito de R$ %.2f realizado com sucesso. Novo saldo: R$ %.2f%n", valor, this.saldo);
    }

    //sacar
    public abstract void sacar (double valor);

    //transferir
    public void transferir(Conta destino, double valor) {
        this.sacar(valor);
        destino.depositar(valor);
    }
    
    //consultar saldo
    public void consultarSaldo(){
        System.out.printf("Saldo atual: R$ %.2f%n", this.saldo);
    }

    //getters
    public String getNumero(){
        return numero;
    }
    public Titular getTitular(){
        return titular;
    }
    public double getSaldo(){
        return saldo;
    }

    //ver conta
    @Override 
    public String toString(){
        return this.getClass().getSimpleName() + "{" +
            "numero='" + numero + '\'' +
            ", titular=" + titular +
            ", saldo=" + saldo +
            '}';
    }      

}
