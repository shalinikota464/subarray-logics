
public class LongestPositiveSubarray {
    public static void main(String[] args) {

        int[] arr = {1, 2, -3, 4, 5, 6, -2, 7};

        int count = 0;
        int max = 0;

        int start = 0;
        int bestStart = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > 0) {

                if (count == 0) {
                    start = i;
                }

                count++;

                if (count > max) {
                    max = count;
                    bestStart = start;
                }

            } else {
                count = 0;
            }
        }

        System.out.println("Longest Positive Length: " + max);

        System.out.print("Subarray: ");

        for (int i = bestStart; i < bestStart + max; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}