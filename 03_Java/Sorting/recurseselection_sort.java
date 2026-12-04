import java.util.*;

public class Recurseselection_sort {

    void selection_sort(int arr[], int n) {
        if (n == 1) {
            return;
        }

        int min = 0;
        for (int i = 1; i < n; i++) {
            if (arr[i] < arr[min]) {
                min = i;
            }
        }

        int temp = arr[min];
        arr[min] = arr[n - 1];
        arr[n - 1] = temp;

        selection_sort(arr, n - 1);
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

        Recurseselection_sort obj = new Recurseselection_sort();
        obj.selection_sort(arr, n);

        System.out.println("Sorted Array");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
