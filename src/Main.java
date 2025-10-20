import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Simple Calculator (Integer) ===");


        System.out.print("Masukkan angka pertama: ");
        int num1 = scanner.nextInt();


        System.out.print("Masukkan simbol (+, -, *, /): ");
        char simbol = scanner.next().charAt(0);


        System.out.print("Masukkan angka kedua: ");
        int num2 = scanner.nextInt();

        int result;


        switch (simbol) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("Error: Pembagian dengan nol tidak diperbolehkan!");
                    return;
                }
                break;
            default:
                System.out.println("Operator tidak valid!");
                return;
        }

        System.out.println("Hasil: " + result);
        scanner.close();

    }
}
