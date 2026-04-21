import java.util.Arrays;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[] arr = new int[9];
		int sum = 0;

		for (int i = 0; i < 9; i++) {
			arr[i] = sc.nextInt();
			sum += arr[i];
		}

		Arrays.sort(arr);

		int target = sum - 100;

		int fakeI = -1;
		int fakeJ = -1;
		
		
		// 가짜 두 명의 값 찾기
		for (int i = 0; i < 8; i++) {
			for (int j = i + 1; j < 9; j++) {
				if (arr[i] + arr[j] == target) {
					fakeI = i;
					fakeJ = j;
				}
			}
		}
		
		// fakeI, fakeJ만 제외하고 출력
		for(int i = 0; i < 9; i++) {
			if(i != fakeI && i != fakeJ) {
				System.out.println(arr[i]);
			}
		}

	
	}
}