import java.util.Scanner;

class Average {

    double Average() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter count of total number ");
        int n = sc.nextInt();
        double sum = 0;
        for (int i = 1; i <= n; i++) {
            System.out.println("enter number " + (i + 1));
            double num = sc.nextDouble();
            sum += num;

        }
        double average = sum / n;
        System.out.println("the average of four number is " + average);
        return average;
    }

    public static void main(String[] args) {

        Average av = new Average();
        av.Average();

    }

}
