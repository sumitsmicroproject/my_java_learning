package array;

import java.util.Scanner;

class NameinArr {

    public static void main(String[] args) {
        String[] names = new String[7];
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the names");
        for (int i = 0; i < names.length; i++) {
            names[i] = sc.nextLine();

        }
        for (int i = 0; i < names.length; i++) {
            System.out.println((i + 1) + ".." + names[i]);
        }
    }
}
