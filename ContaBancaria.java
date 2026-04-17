// Classe ContaBancaria: Representa uma conta bancária simples
public class ContaBancaria {
    // Atributo privado para armazenar o saldo da conta
    private double saldo;

    // Atributo privado para armazenar o nome do titular da conta
    private String titular;

    // Construtor da classe: Inicializa a conta com saldo zero e o nome do titular
    public ContaBancaria(String titular) {
        this.titular = titular; // Define o titular da conta
        this.saldo = 0.0; // Inicializa o saldo com zero
    }

    // Método para depositar dinheiro na conta
    public void depositar(double valor) {
        // Verifica se o valor do depósito é positivo
        if (valor > 0) {
            saldo += valor; // Adiciona o valor ao saldo
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso."); // Mensagem de confirmação
        } else {
            System.out.println("Valor de depósito deve ser positivo."); // Mensagem de erro
        }
    }

    // Método para sacar dinheiro da conta
    public void sacar(double valor) {
        // Verifica se o valor do saque é positivo e se há saldo suficiente
        if (valor > 0 && valor <= saldo) {
            saldo -= valor; // Subtrai o valor do saldo
            System.out.println("Saque de R$ " + valor + " realizado com sucesso."); // Mensagem de confirmação
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente para saque."); // Mensagem de erro
        } else {
            System.out.println("Valor de saque deve ser positivo."); // Mensagem de erro
        }
    }

    // Método para consultar o saldo atual da conta
    public double consultarSaldo() {
        return saldo; // Retorna o valor do saldo
    }

    // Método para obter o nome do titular da conta
    public String getTitular() {
        return titular; // Retorna o nome do titular
    }
}