import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. 지폐의 개수 N 입력
        int n = sc.nextInt();
        
        long totalAmount = 0; // 총액이 커질 수 있으므로 long 타입 권장

        // 2. N번 반복하며 가로(w), 세로(h) 입력 받기
        for (int i = 0; i < n; i++) {
            int w = sc.nextInt(); // 가로 길이
            int h = sc.nextInt(); // 세로 길이 (값은 받지만 판별에는 사용하지 않음)

            // 3. 가로 길이에 따른 금액 판별
            if (w == 136) {
                totalAmount += 1000;
            } else if (w == 142) {
                totalAmount += 5000;
            } else if (w == 148) {
                totalAmount += 10000;
            } else if (w == 154) {
                totalAmount += 50000;
            }
        }

        // 4. 최종 결과 출력
        System.out.println(totalAmount);
        
        sc.close();
    }
}