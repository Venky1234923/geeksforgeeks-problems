
class Solution {
    public int longestSubarray(int arr[]) {

        int count = 0;
        int max = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] >= 0) {
                count++;
            } else {
                count = 0;
            }

            if (count > max) {
                max = count;
            }
        }

        return max;
    }
}
