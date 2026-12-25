
class Solution {
    public int countSubarray(int[] arr, int k) {

        long ans = 0;
        int n = arr.length;

        for (int i = 0; i < n; i++) {

            boolean found = false;

            for (int j = i; j < n; j++) {

                if (arr[j] > k) {
                    found = true;
                }

                if (found) {
                    ans++;
                }
            }
        }

        return (int)(ans % 1000000007);
    }
}
