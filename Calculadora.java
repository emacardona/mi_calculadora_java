import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
   
        Scanner scanner = new Scanner(System.in);

        double num1, num2;
        char operador;

        System.out.println("--- CALCULADORA EN JAVA ---");

        System.out.print("Ingresa el primer número: ");
        num1 = scanner.nextDouble();

        System.out.print("Ingresa la operación (+, -, *, /): ");
        operador = scanner.next().charAt(0);
 
        System.out.print("Ingresa el segundo número: ");
        num2 = scanner.nextDouble();

        switch (operador) {
            case '+':
                System.out.println("Resultado: " + (num1 + num2));
                break;
            case '-':
                System.out.println("Resultado: " + (num1 - num2));
                break;
            case '*':
                System.out.println("Resultado: " + (num1 * num2));
                break;
            case '/':
                if (num2 != 0) {
                    System.out.println("Resultado: " + (num1 / num2));
                } else {
                    System.out.println("Error: No se puede dividir por cero.");
                }
                break;
            default:
                System.out.println("Error: Operación no válida.");
        }

        scanner.close();
    }
}