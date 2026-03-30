import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        // Mateus Augusto de Mello Orlandi
        // 1252211623445
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        double numero1 = scanner.nextDouble();

        System.out.print("Digite o segundo número: ");
        double numero2 = scanner.nextDouble();

        System.out.println("Escolha a operação ( +, -, *, / ): ");
        String operacao = scanner.next();

        switch (operacao){
            case "+":
                System.out.println("Resultado: " + (numero1 + numero2));
            break;
            case "-":
                System.out.println("Resultado: " + (numero1 - numero2));
            break;
            case "*":
                System.out.println("Resultado: " + (numero1 * numero2));
            break;
            case "/":
                if (numero2 != 0) {
                    System.out.println("Resultado:" + (numero1 / numero2));
                } else {
                    System.out.println("Erro: Divisão por zero não é permitida.");
                }
                break;
                default:
                System.out.println("Operação inválida.");

                scanner.close();
        
        }

    }
}
