import java.util.*;

public class Recursebubble_sort {

    void bubbleSort(int arr[], int n) {
        if (n == 1) {
            return;
        }

        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                int temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;
            }
        }

        bubbleSort(arr, n - 1);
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

        Recursebubble_sort obj = new Recursebubble_sort();
        obj.bubbleSort(arr, n);

        System.out.println("Sorted Array");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
