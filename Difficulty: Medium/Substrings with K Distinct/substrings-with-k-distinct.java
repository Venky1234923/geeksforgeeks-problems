import java.util.*;
class Solution {
    public int countSubstr(String s, int k) {
        return atMost(s,k) - atMost(s,k-1);
    }
    static int atMost(String s, int k) {
        if(k < 0)
            return 0;
        int l = 0, r = 0;
        int count = 0;
        HashMap<Character,Integer> hm = new HashMap<>();
        while(r < s.length())
        {
            char ch = s.charAt(r);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
            while(hm.size() > k)
            {
                char ch1 = s.charAt(l);
                hm.put(ch1,hm.get(ch1)-1);
                if(hm.get(ch1) == 0)
                    hm.remove(ch1);
                l++;
            }
            count = count + (r-l+1);
            r++;
        }

        return count;
    }
}