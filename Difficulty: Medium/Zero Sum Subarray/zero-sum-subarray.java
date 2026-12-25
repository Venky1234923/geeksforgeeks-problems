class Solution {
    public boolean subArrayExists(int arr[]) {
        HashSet<Integer> hs = new HashSet<>();

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (sum == 0 || hs.contains(sum)) {
                return true;
            }

            hs.add(sum);
        }

        return false;
    }
}
