import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double num1, num2;
        char operacion;
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n--- CALCULADORA CON JAVA ---");
            System.out.print("Ingrese la operacion (+, -, *, /, p: potencia, r: raiz, s: salir): ");
            operacion = scanner.next().charAt(0);

            if (operacion == 's') {
                continuar = false;
                System.out.println("Saliendo...");
                break;
            }

            switch (operacion) {
                case '+':
                    System.out.print("Ingrese el primer numero: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Ingrese el segundo numero: ");
                    num2 = scanner.nextDouble();
                    System.out.println("Resultado: " + (num1 + num2));
                    break;
                case '-':
                    System.out.print("Ingrese el primer numero: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Ingrese el segundo numero: ");
                    num2 = scanner.nextDouble();
                    System.out.println("Resultado: " + (num1 - num2));
                    break;
                case '*':
                    System.out.print("Ingrese el primer numero: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Ingrese el segundo numero: ");
                    num2 = scanner.nextDouble();
                    System.out.println("Resultado: " + (num1 * num2));
                    break;
                case '/':
                    System.out.print("Ingrese el primer numero: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Ingrese el segundo numero: ");
                    num2 = scanner.nextDouble();
                    if (num2 != 0) {
                        System.out.println("Resultado: " + (num1 / num2));
                    } else {
                        System.out.println("Error: Division por cero no permitida.");
                    }
                    break;
                case 'p':
                    System.out.print("Ingrese la base: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Ingrese el exponente: ");
                    num2 = scanner.nextDouble();
                    System.out.println("Resultado: " + Math.pow(num1, num2));
                    break;
                case 'r':
                    System.out.print("Ingresa el numero: ");
                    num1 = scanner.nextDouble();
                    if (num1 >= 0) {
                        System.out.println("Resultado: " + Math.sqrt(num1));
                    } else {
                        System.out.println("Error: No se puede calcular raiz de un negativo.");
                    }
                    break;
                default:
                    System.out.println("Operacion invalida.");
            }
        }
        scanner.close();
    }
}