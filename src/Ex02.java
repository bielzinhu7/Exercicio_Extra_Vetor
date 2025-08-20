import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a quantidade de elementos: ");
        int n = scanner.nextInt();

        if (n == 1) {
            System.out.println("É palíndromo.");
            return;
        }

        int[] x = new int[n];
        System.out.println("Digite os elementos do array:");
        for (int i = 0; i < n; i++) {
            System.out.print("Digite o valor do elemento " + (i + 1) + ": ");
            x[i] = scanner.nextInt();
        }

        int i = 0;
        while (i < n / 2 && x[i] == x[n - i - 1]) {
            i++;
        }

        if (i == n / 2) {
            System.out.println("É palíndromo.");
        } else {
            System.out.println("Não é palíndromo.");
        }

        scanner.close();
    }
}
