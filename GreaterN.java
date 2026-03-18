
import java.util.Scanner;

public class GreaterN {

    int GreaterN() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter count of total number ");
        int n = sc.nextInt();
        int greater = Integer.MIN_VALUE;
        for (int i = 1; i <= n; i++) {
            System.out.println("enter number " + (i + 1));
            int num = sc.nextInt();
            if (num > greater) {
                greater = num;
            }
        }
        System.out.println("the greater number is " + greater);
        return greater;

    }

    public static void main(String[] args) {

        GreaterN greaterN = new GreaterN();
        greaterN.GreaterN();
    }
}
