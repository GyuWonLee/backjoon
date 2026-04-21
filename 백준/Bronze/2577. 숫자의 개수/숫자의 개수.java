import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scan = new Scanner (System.in);
		int A = scan.nextInt();
		int B = scan.nextInt();
		int C = scan.nextInt();
		int mul = A*B*C;
		
		int[] arr = new int[10];
		do {
			arr[mul%10] ++;
			mul /= 10;
		}while(mul!=0);
		
		for(int i = 0; i <arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

}
