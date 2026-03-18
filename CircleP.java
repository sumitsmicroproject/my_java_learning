
import java.util.Scanner;

class CircleP {

    int Circummference() {
        double pi = 3.14;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter radius of circle ");
        double r = sc.nextDouble();
        double circumference = 2 * pi * r;
        System.out.println("the circumference of circle is " + circumference);
        return (int) circumference;
    }

    public static void main(String[] args) {

        CircleP circleP = new CircleP();
        circleP.Circummference();
    }
}
