
class Solution {
    public int exactlyK(int arr[], int k) {
        return atMost(arr, k) - atMost(arr, k - 1);
    }
    static int atMost(int arr[], int k) {
        int l = 0, r = 0;
        int ans = 0;
        HashMap<Integer, Integer> hm = new HashMap<>();
        while (r < arr.length) {
            hm.put(arr[r], hm.getOrDefault(arr[r], 0) + 1);
            while (hm.size() > k) {
                hm.put(arr[l], hm.get(arr[l]) - 1);
                if (hm.get(arr[l]) == 0) {
                    hm.remove(arr[l]);
                }
                l++;
            }
            ans += r - l + 1;
            r++;
        }
        return ans;
    }
}
