
class Solution {
    public int maxSubarrayXOR(int[] arr, int k) {

        int xor = 0;
        int max = 0;

        for (int i = 0; i < k; i++) {
            xor = xor ^ arr[i];
        }

        max = xor;

        for (int i = k; i < arr.length; i++) {

            xor = xor ^ arr[i - k];
            xor = xor ^ arr[i];

            if (xor > max) {
                max = xor;
            }
        }

        return max;
    }
}
