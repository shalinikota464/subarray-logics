
public class MaximumSumSizeK {
    public static void main(String[] args) {

        int[] arr = {2, 4, 1, 5, 3};
        int k = 3;

        int max = Integer.MIN_VALUE;

        for (int i = 0; i <= arr.length - k; i++) {

            int sum = 0;

            for (int j = i; j < i + k; j++) {
                sum += arr[j];
            }

            if (sum > max) {
                max = sum;
            }
        }

        System.out.println("Maximum Sum of Size K: " + max);
    }
}