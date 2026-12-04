#include <stdio.h>

void merge(int arr[], int low, int mid, int high);
void merge_sort(int arr[], int low, int high)
{
    int mid;
    if (low == high)
    {
        return;
    }
    mid = (low + high) / 2;
    merge_sort(arr, low, mid);
    merge_sort(arr, mid + 1, high);
    merge(arr, low, mid, high);
}

void merge(int arr[], int low, int mid, int high)
{
    int i, j, k;
    int left[mid - low + 1];
    int right[high - mid];

    for (i = 0; i < mid - low + 1; i++)
        left[i] = arr[low + i];

    for (j = 0; j < high - mid; j++)
        right[j] = arr[mid + 1 + j];

    i = 0;
    j = 0;
    k = low;
    while (i < mid - low + 1 && j < high - mid)
    {
        if (left[i] <= right[j])
        {
            arr[k] = left[i];
            i++;
        }
        else
        {
            arr[k] = right[j];
            j++;
        }
        k++;
    }
    while (i < mid - low + 1)
    {
        arr[k] = left[i];
        i++;
        k++;
    }
    while (j < high - mid)
    {
        arr[k] = right[j];
        j++;
        k++;
    }
}

int main()
{
    int arr[50], n, i;

    printf("Enter number of elements: ");
    scanf("%d", &n);

    if (n < 1 || n > 50)
    {
        printf("Invalid number of elements\n");
        return 1;
    }

    printf("Enter %d elements: ", n);
    for (i = 0; i < n; i++)
        scanf("%d", &arr[i]);

    merge_sort(arr, 0, n - 1);

    printf("Sorted array: ");
    for (i = 0; i < n; i++)
        printf("%d ", arr[i]);
    printf("\n");

    return 0;
}
