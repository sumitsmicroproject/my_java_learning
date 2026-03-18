
import java.util.Scanner;

public class SumOFn {

    int SumOFn() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter count of total number ");
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            int num = sc.nextInt();
            if (num % 2 != 0) {
                sum += num;

            }
        }
        System.out.println("the sum of odd number is " + sum);
        return sum;
    }

    public static void main(String[] args) {

        SumOFn sumOfOdd = new SumOFn();
        sumOfOdd.SumOFn();
    }
}
