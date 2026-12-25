
class Solution {
    public int smallestSubWithSum(int[] arr, int x) {
        int l = 0, r = 0;
        int sum = 0;
        int ans = Integer.MAX_VALUE;

        while (r < arr.length) {
            sum += arr[r];

            while (sum > x) {
                ans = Math.min(ans, r - l + 1);
                sum -= arr[l];
                l++;
            }

            r++;
        }

        if (ans == Integer.MAX_VALUE) {
            return 0;
        }

        return ans;
    }
}
