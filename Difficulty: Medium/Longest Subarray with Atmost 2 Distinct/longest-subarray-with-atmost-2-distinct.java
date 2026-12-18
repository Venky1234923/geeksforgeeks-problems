import java.util.*;

class Solution {
    public int totalElements(int[] arr) {

        int l = 0, r = 0;
        int max = 0;

        HashMap<Integer, Integer> hm = new HashMap<>();

        while(r < arr.length) {

            int ch = arr[r];
            hm.put(ch, hm.getOrDefault(ch, 0) + 1);

            while(hm.size() > 2) {

                int ch1 = arr[l];
                hm.put(ch1, hm.get(ch1) - 1);

                if(hm.get(ch1) == 0) {
                    hm.remove(ch1);
                }

                l++;
            }

            max = Math.max(max, r - l + 1);
            r++;
        }

        return max;
    }
}