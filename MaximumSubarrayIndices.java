
public class MaximumSubarrayIndices {
    public static void main(String[] args) {

        int[] arr = {2, -4, 3, -1, 5};

        int max = Integer.MIN_VALUE;
        int start = 0;
        int end = 0;

        for (int i = 0; i < arr.length; i++) {

            int sum = 0;

            for (int j = i; j < arr.length; j++) {

                sum += arr[j];

                if (sum > max) {
                    max = sum;
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Maximum Sum: " + max);
        System.out.println("Starting Index: " + start);
        System.out.println("Ending Index: " + end);

        System.out.print("Subarray: ");

        for (int i = start; i <= end; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}