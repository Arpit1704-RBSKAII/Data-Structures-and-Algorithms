import java.util.*;

class Solution {

    public int[] bubble_Sort(int[] arr) {

        int n = arr.length;

        for (int i = n - 1; i >= 0; i--) {
            int didSwap = 0;
            for (int j = 0; j < i; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    didSwap = 1;
                }
            }
            if (didSwap == 0)
                break;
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

        Solution obj = new Solution();
        obj.bubble_Sort(arr);

        System.out.println("Sorted Array");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
