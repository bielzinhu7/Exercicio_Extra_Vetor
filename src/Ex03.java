import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a quantidade de elementos: ");
        int n = scanner.nextInt();

        int[] x = new int[n];
        System.out.println("Digite os elementos do array:");
        for (int i = 0; i < n; i++) {
            System.out.print("Digite o valor do elemento " + (i + 1) + ": ");
            x[i] = scanner.nextInt();
        }

        System.out.print("Digite o número de rotações (k): ");
        int k = scanner.nextInt();

        if (k == 0 || n <= 1) {
            System.out.println("Array após rotação:");
            for (int i = 0; i < n; i++) {
                System.out.print(x[i] + " ");
            }
            scanner.close();
            return;
        }

        k = k % n;


        int[] temp = new int[k];
        for (int i = 0; i < k; i++) {
            temp[i] = x[n - k + i];
        }

        for (int i = n - 1; i >= k; i--) {
            x[i] = x[i - k];
        }

        for (int i = 0; i < k; i++) {
            x[i] = temp[i];
        }

        System.out.println("Array após rotação:");
        for (int i = 0; i < n; i++) {
            System.out.print(x[i] + " ");
        }

        scanner.close();
    }
}

