package array.Array;

import java.util.Scanner;

public class twoD {

    public static int[][] PrintMatrix(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + "|");

            }
            System.out.println();
        }
        return arr;
    }

    static int[][] InputMatrix() {
        Scanner sc = new Scanner(System.in);
        System.out.println("plss enter number of rows and column respectively");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] Arr = new int[r][c];

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.println("enter value in a" + i + j);
                Arr[i][j] = sc.nextInt();

            }
        }
        return Arr;

    }

    public static int SumArr(int[][] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                sum += arr[i][j];

            }

        }
        return sum;
    }

    static int[] RowwiseSum(int[][] arr) {
        int sum = 0;

        int[] Sumlist = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {
                sum += arr[i][j];

            }
            Sumlist[i] = sum;
            sum = 0;

        }
        return Sumlist;

    }

    public static void main(String[] args) {
        int[][] Arr = InputMatrix();
        PrintMatrix(Arr);
        System.out.println("sum of array " + SumArr(Arr));
        int[] SumL = RowwiseSum(Arr);
        for (int i = 0; i < SumL.length; i++) {
            System.out.println("sum of row " + i + 1 + "  " + SumL[i]);
        }

    }
}
