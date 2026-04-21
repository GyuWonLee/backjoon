import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean[][] board = new boolean[100][100];

		int N = sc.nextInt(); // 색종이의 개수

		for (int tc = 1; tc <= N; tc++) {
			int x = sc.nextInt(); // 왼쪽에서 떨어진 거리
			int y = sc.nextInt(); // 아래에서 떨어진 거리

			for (int i = x; i < x + 10; i++) {
				for (int j = y; j < y + 10; j++) {
					board[i][j] = true;
				}
			}
		}

		int area = 0;
		for (int i = 0; i < 100; i++) {
			for (int j = 0; j < 100; j++) {
				if (board[i][j]) {
					area++;
				}
			}
		}

		System.out.println(area);

	}
}
