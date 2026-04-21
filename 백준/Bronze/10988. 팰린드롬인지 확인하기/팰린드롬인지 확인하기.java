import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.next();

        StringBuilder sb = new StringBuilder(str);

        sb.reverse();

        if (str.equals(sb.toString())) {

            System.out.println("1");

        } else {

            System.out.println("0");

        }

    }

}