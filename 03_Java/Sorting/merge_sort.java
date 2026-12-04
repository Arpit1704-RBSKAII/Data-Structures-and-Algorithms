import java.util.*;

public class merge_sort {

    void merge(int arr[], int low, int mid, int high) {
        int i, j, k;

        int left[] = new int[mid - low + 1];
        int right[] = new int[high - mid];

        for (i = 0; i < mid - low + 1; i++)
            left[i] = arr[low + i];

        for (j = 0; j < high - mid; j++)
            right[j] = arr[mid + 1 + j];

        i = 0;
        j = 0;
        k = low;

        while (i < mid - low + 1 && j < high - mid) {
            if (left[i] <= right[j]) {
                arr[k] = left[i];
                i++;
            } else {
                arr[k] = right[j];
                j++;
            }
            k++;
        }

        while (i < mid - low + 1) {
            arr[k] = left[i];
            i++;
            k++;
        }

        while (j < high - mid) {
            arr[k] = right[j];
            j++;
            k++;
        }
    }

    // Your original recursive method
    private void mergeSort(int arr[], int low, int high) {
        if (low < high) {
            int mid = low + (high - low) / 2;

            mergeSort(arr, low, mid);
            mergeSort(arr, mid + 1, high);

            merge(arr, low, mid, high);
        }
    }

    // Wrapper method required by Main.java
    public int[] mergeSort(int arr[]) {
        if (arr.length > 1) {
            mergeSort(arr, 0, arr.length - 1);
        }

        return arr;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the elements");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        merge_sort obj = new merge_sort();
        obj.mergeSort(arr);

        System.out.println("Sorted Array");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
