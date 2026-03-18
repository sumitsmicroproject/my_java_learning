package array;

public class MaxMin {

    public static int[] MinMaxFunc(int Arr[]) {
        int max = 0;
        int min = 0;

        for (int i = 0; i < Arr.length; i++) {
            if (Arr[i] > max) {
                max = Arr[i];
            } else if (Arr[i] < min) {
                min = Arr[i];
            }
        }
        System.out.println("max is " + max);
        System.out.println("min is " + min);
        return new int[]{max, min};

    }

    public static void main(String[] args) {
        int[] num = {21, 34, 56, 78, 90, 12};
        int[] val = MinMaxFunc(num);
        System.out.println("max is " + val[0]);
        System.out.println("min is " + val[1]);

    }

}
