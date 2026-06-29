import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int a = 10;
        int b = 40;
        int conta = a + b;

        double c = 20.5;
        double d = 30.5;
        double conta2 = c + d;

        char f = 'A';

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número inteiro: ");
        int numero = scanner.nextInt();

        System.out.println("Digite um número decimal: ");
        double numeroDecimal = scanner.nextDouble();

        scanner.close();

        if (numero > 0) {
            System.out.println("O número digitado é positivo.");
        } else if (numero < 0) {
            System.out.println("O número digitado é negativo.");
        } else {
            System.out.println("O número digitado é zero.");
        }

        System.out.println("O número digitado foi: " + numero);
        System.out.println("O número decimal digitado foi: " + numeroDecimal);
        System.out.println(conta);
        System.out.println(conta2);
        System.out.println(f);
    }
}