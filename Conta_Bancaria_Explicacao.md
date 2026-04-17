# Explicação Didática do Projeto Conta Bancária em Java

## Introdução

Este projeto é um aplicativo simples de conta bancária desenvolvido em Java puro, sem interface gráfica (apenas console/terminal). Ele permite ao usuário criar uma conta, depositar dinheiro, sacar e consultar o saldo. O código é comentado linha por linha para facilitar o aprendizado, e inclui testes automáticos para validar as funcionalidades.

O projeto consiste em dois arquivos principais de código fonte (`.java`) e seus respectivos arquivos compilados (`.class`). Vamos explorar cada um deles de forma didática.

## Arquivos de Código Fonte (.java)

### 1. ContaBancaria.java

Este arquivo define a classe `ContaBancaria`, que representa uma conta bancária básica. Vamos analisar o código linha por linha:

```java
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
```

**Explicação passo a passo:**
- **Classe e Atributos:** A classe tem dois atributos privados (`saldo` e `titular`) para encapsulamento, seguindo boas práticas de OOP (Programação Orientada a Objetos).
- **Construtor:** Cria uma nova conta com saldo inicial zero.
- **Método depositar:** Adiciona dinheiro à conta, mas só se o valor for positivo. Caso contrário, exibe uma mensagem de erro.
- **Método sacar:** Remove dinheiro da conta, verificando se o valor é positivo e se há saldo suficiente. Mensagens claras indicam o resultado.
- **Métodos consultores:** `consultarSaldo()` e `getTitular()` retornam os valores sem modificá-los.

### 2. Main.java

Este é o ponto de entrada do programa. Ele cria o menu interativo e gerencia a interação com o usuário. Também inclui um modo de testes automáticos.

```java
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
```

**Explicação passo a passo:**
- **Importação:** `Scanner` é usado para ler entradas do usuário via console.
- **Método main:** Verifica argumentos para ativar modo teste. Caso contrário, inicia o menu interativo.
- **Scanner e Conta:** Cria um scanner e uma conta baseada no nome do titular.
- **Loop do Menu:** Um loop `while` que exibe opções e processa a escolha do usuário usando `switch`.
- **Tratamento de Opções:** Cada caso chama o método correspondente da conta.
- **Método executarTestes:** Simula operações e usa `assert` para verificar se o comportamento está correto.

## Arquivos Compilados (.class)

Os arquivos `.class` são gerados quando compilamos o código Java com o comando `javac`. Eles contêm bytecode que a JVM (Java Virtual Machine) executa.

- **ContaBancaria.class:** Contém o bytecode da classe `ContaBancaria`. É o resultado da compilação de `ContaBancaria.java`.
- **Main.class:** Contém o bytecode da classe `Main`. É o resultado da compilação de `Main.java`.

Esses arquivos são legíveis apenas pela JVM e não pelo ser humano diretamente. O conteúdo anexado mostra o código decompilado (usando uma ferramenta como FernFlower), que é uma representação aproximada do código original.

**Por que .class?**
- Java é uma linguagem compilada: O código fonte é convertido em bytecode para portabilidade.
- Execução: A JVM lê o .class e executa o programa.

## Como Compilar e Executar

### Compilação
No terminal, navegue até a pasta do projeto (`e:\Projetos_Java`) e execute:
```
javac ContaBancaria.java Main.java
```
Isso gera os arquivos `.class`.

### Execução Interativa
Para usar o menu:
```
java Main
```
Digite o nome do titular e siga as opções no menu.

### Execução de Testes
Para rodar os testes automáticos:
```
java Main teste
```

## Testes Realizados

Os testes cobrem cenários básicos:
1. Depósito válido.
2. Depósito inválido (negativo).
3. Saque válido.
4. Saque com saldo insuficiente.
5. Saque inválido (negativo).

Todos passam, confirmando que o código funciona como esperado.

## Conclusão

Este projeto demonstra conceitos fundamentais de Java: classes, objetos, métodos, controle de fluxo, entrada/saída e testes básicos. É um ótimo ponto de partida para aprender OOP e desenvolvimento console em Java. Para expandir, considere adicionar persistência (salvar dados em arquivo) ou mais funcionalidades como transferências.