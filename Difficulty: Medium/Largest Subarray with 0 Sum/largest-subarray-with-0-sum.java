
import java.util.*;

class Solution {
    int maxLength(int arr[]) {
        HashMap<Integer, Integer> hm = new HashMap<>();

        int sum = 0;
        int ans = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (sum == 0) {
                ans = i + 1;
            }

            if (hm.containsKey(sum)) {
                ans = Math.max(ans, i - hm.get(sum));
            }
            else {
                hm.put(sum, i);
            }
        }

        return ans;
    }
}
