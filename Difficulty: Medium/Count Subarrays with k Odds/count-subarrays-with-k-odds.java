
class Solution {
    static int atMost(int[] arr, int k) {
        int l = 0, r = 0;
        int count = 0;
        int ans = 0;

        while (r < arr.length) {
            if (arr[r] % 2 != 0) {
                count++;
            }

            while (count > k) {
                if (arr[l] % 2 != 0) {
                    count--;
                }
                l++;
            }

            ans += r - l + 1;
            r++;
        }

        return ans;
    }
    public int countSubarrays(int[] arr, int k) {
        return atMost(arr, k) - atMost(arr, k - 1);
    }
}
