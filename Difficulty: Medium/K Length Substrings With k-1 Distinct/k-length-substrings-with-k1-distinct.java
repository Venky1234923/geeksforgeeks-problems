class Solution {
    public int substrCount(String s, int k) {
        // code here
        int l = 0;
        int count = 0;
        HashMap<Character, Integer> hm = new HashMap<>();
        for(int r = 0; r < s.length(); r++) {
            char ch = s.charAt(r);
            hm.put(ch, hm.getOrDefault(ch, 0) + 1);
            if(r - l + 1 > k) {
                char ch1 = s.charAt(l);
                hm.put(ch1, hm.get(ch1) - 1);
                if(hm.get(ch1) == 0) {
                    hm.remove(ch1);
                }
                l++;
            }
            if(r - l + 1 == k && hm.size() == k - 1) {
                count++;
            }
        }
        return count;
    }
}