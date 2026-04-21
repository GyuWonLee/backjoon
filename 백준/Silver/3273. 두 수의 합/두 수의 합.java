import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int x = sc.nextInt();

        boolean[] seen = new boolean[1000001];
        int cnt = 0;

        for (int i = 0; i < n; i++) {
            int need = x - arr[i];

            // need가 가능한 범위이고, 이전에 need를 본 적이 있으면 쌍 성립
            if (need >= 1 && need <= 1000000 && seen[need]) {
                cnt++;
            }

            // 현재 값 기록
            seen[arr[i]] = true;
        }

        System.out.println(cnt);
    }
}