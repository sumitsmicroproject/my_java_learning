
public class quickSort {

    public static void quicksort(int[] arr, int high, int low) {
        /*steps for this sorting 
        1.base case 
        2.pivot fixing
        3.left part recursion 
        4.right part recursion   */
        if (low < high) {
            int pi = partion(arr, high, low);
            quicksort(arr, pi - 1, low);
            quicksort(arr, high, pi + 1);

        }

    }

    public static int partion(int[] arr, int high, int low) {
        /* steps 
        1. initilizing pivot to last element of array
        2.initilising i as low-1 to make space for swapping 
        3.loop for scanning and swapping of smallest element and ith element 
        4.placing pivot at  correct pos
        5. return i+1 the pos of pivot 
         */

        int pi = high;
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < arr[high]) {
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }

        }
        int temp = arr[high];
        arr[high] = arr[i + 1];
        arr[i + 1] = temp;
        return i + 1;
    }

    public static void main(String[] args) {
        int[] arr = {5, 3, 7, 2, 9, 1, 4};
        quicksort(arr, arr.length - 1, 0);
        for (int i = 0; i < arr.length - 1; i++) {
            System.out.print(arr[i] + " ,");
        }
    }

}
