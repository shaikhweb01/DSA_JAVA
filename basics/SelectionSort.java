public class SelectionSort {
    public static void main(String[] args) {
        int[] num = {2, 4, 5, 1};
        int n = num.length;

        for (int i = 0; i < n - 1; i++) {
            int smallest = i;

            // Find the index of the smallest element in the unsorted portion
            for (int j = i + 1; j < n; j++) {
                if (num[j] < num[smallest]) {
                    smallest = j;
                }
            }

            // Swap the found smallest element with the first element
            int temp = num[smallest];
            num[smallest] = num[i];
            num[i] = temp;
        }

        // Print the sorted array
        for (int i = 0; i < n; i++) {
            System.out.println(num[i] + " ");
        }
    }
}

