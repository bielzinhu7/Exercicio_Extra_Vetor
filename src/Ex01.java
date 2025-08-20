import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a quantidade de elementos: ");
        int n = scanner.nextInt();

        if (n == 1) {
            System.out.println("É serrilhado.");
            return;
        }

        int[] x = new int[n];
        System.out.println("Digite os elementos do array:");
        for (int i = 0; i < n; i++) {
            System.out.print("Digite o valor do elemento " + (i + 1) + ": ");
            x[i] = scanner.nextInt();
        }

        int alternancia = 0;

        for (int i = 0; i < n - 1; i++) {
            if (x[i] == x[i + 1]) {
                System.out.println("Não é serrilhado.");
                scanner.close();
                return;
            }

            if (x[i] < x[i + 1]) {
                if (alternancia == 1) {
                    System.out.println("Não é serrilhado.");
                    scanner.close();
                    return;
                }
                alternancia = 1;
            } else {
                if (alternancia == -1) {
                    System.out.println("Não é serrilhado.");
                    scanner.close();
                    return;
                }
                alternancia = -1;
            }
        }

        System.out.println("É serrilhado.");
        scanner.close();
    }
}
