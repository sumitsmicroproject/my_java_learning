
public class checkSort {

    public static void CheckFunction(int[] Arr) {
        int var = 1;
        for (int i = 0; i < Arr.length - 1; i++) {
            if (Arr[i] > Arr[i + 1]) {
                var = 0;
                break;
            }
        }
        if (var == 1) {
            System.out.println("yes it is in ascending order "
            );

        } else {
            System.out.println("no it is  not in ascending order");
        }
    }

    public static void main(String[] args) {
        int[] arr1 = {21, 32, 45, 98, 8};
        CheckFunction(arr1);

    }
}
