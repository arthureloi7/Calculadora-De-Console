import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        System.out.println("### Calculadora de Console ###");

        while (continuar){
            System.out.println("\n-------------------------------");
            System.out.println("Escolha uma das operações (+, -, *, /) Ou Digite S para sair");
            String operacao = scanner.next();
            if (operacao.equalsIgnoreCase("S")){
                continuar = false;
                System.out.println("Encerrando a Calculadora");
                break;

            }
            if (!operacao.matches("[+\\-*/]")) {
                System.err.println("Operação inválida. Tente novamente.");
                continue;
            }

            System.out.println("Digite o primeiro numero");
            double num1 = scanner.nextDouble();
            System.out.println("Digite o segundo numero");
            double num2 = scanner.nextDouble();
            double resultado = 0;
            switch (operacao){
                case "+":
                    resultado = num1 + num2;
                    break;
                case "-":
                    resultado = num1 - num2;
                    break;
                case"*":
                    resultado = num1 * num2;
                    break;
                case "/":
                    if (num2 !=0){
                        resultado = num1 / num2;
                    } else {
                        System.out.println("Não é permitido divisão por 0");
                        continue;
                    }
                    break;

            }
            System.out.printf("Resultado: %.2f %s %.2f = %.2f\n", num1, operacao, num2, resultado);

        }
        scanner.close();

    }
}

