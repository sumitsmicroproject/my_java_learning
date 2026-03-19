
class mergeSort {

    public static void sort(int[] arr, int si, int ei) {
        if (si >= ei) {
            return;
        }
        int mid = si + (ei - si) / 2;//found mid 
        //dividing into left and right part
        //left
        sort(arr, si, mid);
        //right
        sort(arr, mid + 1, ei);
        //merge
        merge(arr, si, mid, ei);

    }

    public static void merge(int[] arr, int si, int mid, int ei) {
        //initilizing size of left and rigt array
        int n1 = mid - si + 1;
        int n2 = ei - mid;
        // initilizing temp array
        int left[] = new int[n1];
        int right[] = new int[n2];
        //copying elements  in right and left array
        for (int i = 0; i < n1; i++) {
            left[i] = arr[si + i];

        }
        for (int i = 0; i < n2; i++) {
            right[i] = arr[mid + 1 + i];

        }
        //comparison and copy in originial array 
        int i = 0, j = 0, k = si;
        while (i < n1 && j < n2) {
            if (left[i] <= right[j]) {
                arr[k] = left[i];
                i++;
            } else {
                arr[k] = right[j];
                j++;

            }
            k++;
        }//copying remaining of left
        while (i < n1) {
            arr[k] = left[i];
            i++;
            k++;
        }//copying remaining of right
        while (j < n2) {
            arr[k] = right[j];
            j++;
            k++;
        }

    }

    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 6, 2, 1, 9, 0, 4, 2};
        sort(arr, 0, arr.length - 1);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

}
