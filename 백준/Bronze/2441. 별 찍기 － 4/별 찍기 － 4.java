import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {          // 행
            for (int j = 0; j < n; j++) {      // 열
                if (j >= i)
                    System.out.print("*");
                else
                	System.out.print(" ");
            }
            System.out.println();
        }

        sc.close();
    }
}