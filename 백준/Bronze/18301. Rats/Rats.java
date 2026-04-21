import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        long n1 = sc.nextLong();
        long n2 = sc.nextLong();
        long n12 = sc.nextLong();
        
        long result = ((n1 + 1) * (n2 + 1)) / (n12 + 1) - 1;
        
        System.out.println(result);
        
        sc.close();
    }
}