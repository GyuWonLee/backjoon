import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt(); // 수의 개수
		int m = sc.nextInt(); // 구간합 질문 개수

		int[] arr = new int[n + 1];  // 부분 합을 저장할 배열
		arr[0] = 0; // 0번째 인덱스를 0으로 초기화

		// 수열 입력
		for (int i = 0; i < n; i++) {
			arr[i + 1] = arr[i] + sc.nextInt();
		}

		for(int i = 0; i < m; i++) {
			int a = sc.nextInt(); // 구간a 
			int b = sc.nextInt(); // 구간 b까지
			System.out.println(arr[b] - arr[a - 1]);
		}
	}
}