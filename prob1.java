import java.util.Scanner;

public class prob1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char ch = sc.nextLine().charAt(0);
        int N = sc.nextInt();

        int[][] matrix = new int[N][N];
        int val = 1;

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                matrix[i][j] = val++;
            }
        }

        int[][] result = new int[N][N];
        int sum = 0;

        switch (ch) {
            case 'Z':
                for (int j = 0; j < N; j++) {
                    result[0][j] = matrix[0][j];
                    sum += matrix[0][j];
                }
                for (int j = 0; j < N; j++) {
                    result[N - 1][j] = matrix[N - 1][j];
                    sum += matrix[N - 1][j];
                }
                for (int i = 1; i < N - 1; i++) {
                    int col = N - 1 - i;
                    result[i][col] = matrix[i][col];
                    sum += matrix[i][col];
                }
                break;

            case 'D':
                for (int i = 0; i < N; i++) {
                    result[i][0] = matrix[i][0];
                    sum += matrix[i][0];
                }
                for (int j = 0; j < N - 1; j++) {
                    result[0][j] = matrix[0][j];
                    sum += matrix[0][j];
                    result[N - 1][j] = matrix[N - 1][j];
                    sum += matrix[N - 1][j];
                }
                for (int i = 1; i < N - 1; i++) {
                    result[i][N - 1] = matrix[i][N - 1];
                    sum += matrix[i][N - 1];
                }
                break;

            case 'A':
                for (int i = 0; i < N; i++) {
                    result[i][i] = matrix[i][i];
                    sum += matrix[i][i];
                    result[i][N - 1 - i] = matrix[i][N - 1 - i];
                    sum += matrix[i][N - 1 - i];
                }
                int mid = N / 2;
                for (int j = 0; j < N; j++) {
                    if (result[mid][j] == 0) {
                        result[mid][j] = matrix[mid][j];
                        sum += matrix[mid][j];
                    }
                }
                break;

            case 'X':
                for (int i = 0; i < N; i++) {
                    result[i][i] = matrix[i][i];
                    sum += matrix[i][i];
                    if (i != N - 1 - i) {
                        result[i][N - 1 - i] = matrix[i][N - 1 - i];
                        sum += matrix[i][N - 1 - i];
                    }
                }
                break;

            default:
                System.out.println("Invalid pattern");
                return;
        }

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println(sum);
        sc.close();
    }
}
// this is just a comment