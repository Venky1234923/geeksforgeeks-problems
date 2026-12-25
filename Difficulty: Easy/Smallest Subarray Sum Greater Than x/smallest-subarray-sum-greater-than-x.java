
class Solution {
    public int smallestSubWithSum(int[] arr, int x) {

        int left = 0;
        int sum = 0;
        int min = Integer.MAX_VALUE;

        for (int right = 0; right < arr.length; right++) {

            sum = sum + arr[right];

            while (sum > x) {

                min = Math.min(min, right - left + 1);

                sum = sum - arr[left];
                left++;
            }
        }

        if (min == Integer.MAX_VALUE) {
            return 0;
        }

        return min;
    }
}
