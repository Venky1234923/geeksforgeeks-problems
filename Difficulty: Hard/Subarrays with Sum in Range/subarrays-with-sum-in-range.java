
class Solution {
    long atMost(int arr[], int k) {
        int left = 0;
        long sum = 0;
        long count = 0;
        for(int right = 0; right < arr.length; right++) {
            sum = sum + arr[right];
            while(sum > k) {
                sum = sum - arr[left];
                left++;
            }
            count = count + (right - left + 1);
        }
        return count;
    }
    public int countSubarray(int[] arr, int l, int r) {
        return (int)(atMost(arr, r) - atMost(arr, l - 1));
    }
}
