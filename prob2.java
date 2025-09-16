import java.util.Scanner;

public class prob2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int maxSum = Integer.MIN_VALUE;
        int winnerIndex = -1;

        for (int i = 0; i < N; i++) {
            int sum = 0;
            for (int j = 0; j < M; j++) {
                sum += sc.nextInt();
            }
            if (sum > maxSum) {
                maxSum = sum;
                winnerIndex = i;
            }
        }

        System.out.println("Index of the team with max score "+winnerIndex);
        sc.close();
    }
}
