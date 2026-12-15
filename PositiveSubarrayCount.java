

public class PositiveSubarrayCount {
    public static void main(String[] args) {

        int[] arr = {2, -4, 3, -1, 5};

        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            int sum = 0;

            for (int j = i; j < arr.length; j++) {

                sum += arr[j];

                if (sum > 0) {
                    count++;
                }
            }
        }

        System.out.println("Positive Subarrays: " + count);
    }
}