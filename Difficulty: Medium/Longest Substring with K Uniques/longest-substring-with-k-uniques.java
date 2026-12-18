class Solution {
    public int longestKSubstr(String s, int k) {

        int n = s.length();
        int l = 0, r = 0;
        int max = -1;

        HashMap<Character,Integer> hm = new HashMap<>();

        while(r < n)
        {
            char ch = s.charAt(r);
            hm.put(ch, hm.getOrDefault(ch,0)+1);

            while(hm.size() > k)
            {
                char ch1 = s.charAt(l);
                hm.put(ch1, hm.get(ch1)-1);

                if(hm.get(ch1) == 0)
                    hm.remove(ch1);

                l++;
            }

            if(hm.size() == k)
                max = Math.max(max, r-l+1);

            r++;
        }

        return max;
    }
}