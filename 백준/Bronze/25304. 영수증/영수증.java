import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int total = sc.nextInt(); // 영수증 총 금액
        int N = sc.nextInt();     // 물건 종류 수

        int sum = 0; // 실제 계산한 총 금액

        for (int i = 0; i < N; i++) {
            int price = sc.nextInt(); // 가격
            int count = sc.nextInt(); // 개수

            sum += price * count;
        }

        if (sum == total) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}