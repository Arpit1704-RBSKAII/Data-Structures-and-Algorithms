import java.util.*;

public class Insertion_sort {

    public static void insertion_Sort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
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

        Insertion_sort obj = new Insertion_sort();
        obj.insertion_Sort(arr);

        System.out.println("Sorted Array");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
