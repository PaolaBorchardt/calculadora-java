
//Importa a classe Scanner para leitura de entrada do usuário
import java.util.Scanner;

//Declara a classe Calculadora
public class Calculadora {

    // Método principal que inicia a execução do programa
    public static void main(String[] args) {

        // Cria um objeto Scanner para ler a entrada do usuário, inicia com -1 para
        // garantir a entrada no loop
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        // Enquanto a opção não for 0, continua executando o loop
        while (opcao != 0) {

            // Solicita ao usuário os dois números para a operação
            System.out.print("\nDigite o primeiro número: ");
            double numero1 = scanner.nextDouble();

            // O double permite números com casas decimais
            // NextDouble() é um método que já existe dentro da classe Scanner

            System.out.print("Digite o segundo número: ");
            double numero2 = scanner.nextDouble();

            // Exibe o menu de operações disponíveis
            System.out.println("\nEscolha uma operação:1");
            System.out.println("\n1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            // Lê a opção escolhida pelo usuário
            opcao = scanner.nextInt();

            // Declara a variável resultado para armazenar o resultado da operação
            double resultado;

            // %.2f%n formata o número para exibir duas casas decimais
            // O printf é usado para formatar a saída
            // Estrutura switch para decidir qual operação será executada
            switch (opcao) {

                case 1: // Soma
                    resultado = numero1 + numero2;
                    System.out.printf("Resultado: %.2f%n", resultado);
                    break;

                case 2: // Subtração
                    resultado = numero1 - numero2;
                    System.out.printf("Resultado: %.2f%n", resultado);
                    break;

                case 3: // Multiplicação
                    resultado = numero1 * numero2;
                    System.out.printf("Resultado: %.2f%n", resultado);
                    break;

                case 4: // Divisão
                    // Verifica se o segundo número é zero para evitar divisão por zero
                    if (numero2 == 0) {
                        System.out.println("Erro: divisão por zero.");
                    } else {
                        resultado = numero1 / numero2;
                        System.out.printf("Resultado: %.2f%n", resultado);
                    }
                    break;

                case 0: // Sair do programa
                    System.out.println("Programa encerrado.");
                    break;

                default: // Caso o usuário digite uma opção inválida
                    System.out.println("Opção inválida.");
            }
        }
        // Fecha o scanner para evitar vazamento de recursos
        scanner.close();
    }
}
