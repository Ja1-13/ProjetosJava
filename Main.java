// Classe Main: Ponto de entrada do aplicativo de conta bancária
import java.util.Scanner; // Importa a classe Scanner para leitura de entrada do usuário

public class Main {
    public static void main(String[] args) {
        // Verifica se há argumentos de linha de comando para modo teste
        if (args.length > 0 && args[0].equals("teste")) {
            executarTestes(); // Chama o método de testes
            return; // Sai do programa após os testes
        }

        // Cria um objeto Scanner para ler entrada do console
        Scanner scanner = new Scanner(System.in);

        // Solicita o nome do titular da conta
        System.out.print("Digite o nome do titular da conta: ");
        String titular = scanner.nextLine(); // Lê a linha de entrada como string

        // Cria uma nova conta bancária com o titular informado
        ContaBancaria conta = new ContaBancaria(titular);

        // Variável para controlar o loop do menu
        boolean continuar = true;

        // Loop principal do menu
        while (continuar) {
            // Exibe o menu de opções
            System.out.println("\n--- Menu da Conta Bancária ---");
            System.out.println("1. Depositar");
            System.out.println("2. Sacar");
            System.out.println("3. Consultar Saldo");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            // Lê a opção escolhida pelo usuário
            int opcao = scanner.nextInt();

            // Estrutura switch para tratar as opções do menu
            switch (opcao) {
                case 1: // Opção de depósito
                    System.out.print("Digite o valor a depositar: ");
                    double valorDeposito = scanner.nextDouble(); // Lê o valor do depósito
                    conta.depositar(valorDeposito); // Chama o método depositar
                    break;
                case 2: // Opção de saque
                    System.out.print("Digite o valor a sacar: ");
                    double valorSaque = scanner.nextDouble(); // Lê o valor do saque
                    conta.sacar(valorSaque); // Chama o método sacar
                    break;
                case 3: // Opção de consultar saldo
                    System.out.println("Saldo atual: R$ " + conta.consultarSaldo()); // Exibe o saldo
                    break;
                case 4: // Opção de sair
                    continuar = false; // Define continuar como falso para sair do loop
                    System.out.println("Saindo do aplicativo."); // Mensagem de saída
                    break;
                default: // Opção inválida
                    System.out.println("Opção inválida. Tente novamente."); // Mensagem de erro
                    break;
            }
        }

        // Fecha o scanner para liberar recursos
        scanner.close();
    }

    // Método para executar testes automáticos
    public static void executarTestes() {
        System.out.println("Executando testes da Conta Bancária...");

        // Cria uma conta de teste
        ContaBancaria conta = new ContaBancaria("Teste");

        // Teste 1: Depósito positivo
        System.out.println("Teste 1: Depósito de R$ 100");
        conta.depositar(100);
        System.out.println("Saldo esperado: 100, Saldo atual: " + conta.consultarSaldo());
        assert conta.consultarSaldo() == 100 : "Falha no teste 1";

        // Teste 2: Depósito negativo (deve falhar)
        System.out.println("Teste 2: Depósito de R$ -50");
        conta.depositar(-50);
        System.out.println("Saldo esperado: 100, Saldo atual: " + conta.consultarSaldo());
        assert conta.consultarSaldo() == 100 : "Falha no teste 2";

        // Teste 3: Saque válido
        System.out.println("Teste 3: Saque de R$ 50");
        conta.sacar(50);
        System.out.println("Saldo esperado: 50, Saldo atual: " + conta.consultarSaldo());
        assert conta.consultarSaldo() == 50 : "Falha no teste 3";

        // Teste 4: Saque maior que saldo (deve falhar)
        System.out.println("Teste 4: Saque de R$ 100");
        conta.sacar(100);
        System.out.println("Saldo esperado: 50, Saldo atual: " + conta.consultarSaldo());
        assert conta.consultarSaldo() == 50 : "Falha no teste 4";

        // Teste 5: Saque negativo (deve falhar)
        System.out.println("Teste 5: Saque de R$ -10");
        conta.sacar(-10);
        System.out.println("Saldo esperado: 50, Saldo atual: " + conta.consultarSaldo());
        assert conta.consultarSaldo() == 50 : "Falha no teste 5";

        System.out.println("Todos os testes passaram!");
    }
}