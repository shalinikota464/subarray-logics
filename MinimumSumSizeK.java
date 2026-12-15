
public class MinimumSumSizeK {
    public static void main(String[] args) {

        int[] arr = {2, 4, 1, 5, 3};
        int k = 3;

        int min = Integer.MAX_VALUE;

        for (int i = 0; i <= arr.length - k; i++) {

            int sum = 0;

            for (int j = i; j < i + k; j++) {
                sum += arr[j];
            }

            if (sum < min) {
                min = sum;
            }
        }

        System.out.println("Minimum Sum of Size K: " + min);
    }
}