import java.util.Scanner;

public class prob3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int mainDiagSum = 0, secDiagSum = 0;
        int[][] matrix = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < N; i++) {
            mainDiagSum += matrix[i][i];
            secDiagSum += matrix[i][N - 1 - i];
        }
        System.out.println( "Path of wisdom "+mainDiagSum + "\nPath of power  " + secDiagSum);
        sc.close();
    }
}
