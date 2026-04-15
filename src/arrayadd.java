import java.util.Arrays;
public class arrayadd {
    public static void main(String[] args) {
        int[] arr1 = {5, 7, 9};
        int[] arr2 = {25, 52, 66};
        mergesortedarray(arr1, arr2);
    }

    public static void mergesortedarray(int[] arr1, int[] arr2) {
        int n = arr1.length + arr2.length;
        int[] arr = new int[n];
        int index = 0;
        for (int i = 0; i < arr1.length; i++) {
            arr[index] = arr1[i];
            index++;
        }
        for (int i = 0; i < arr2.length; i++) {
            arr[index] = arr2[i];
            index++;
        }
        int i = 0;
        while (i < n - 1) {
            if (arr[i] > arr[i + 1]) {
                int temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;
            }
            i++;
        }
        System.out.println(Arrays.toString(arr));
    }
}

