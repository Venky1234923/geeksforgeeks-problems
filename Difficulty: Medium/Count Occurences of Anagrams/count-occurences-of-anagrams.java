
class Solution {
    int search(String pat, String txt) {
        int count = 0;
        int n = txt.length();
        int m = pat.length();
        if(m > n)
            return 0;
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i = 0; i < m; i++)
        {
            hm.put(pat.charAt(i), hm.getOrDefault(pat.charAt(i),0)+1);
        }
        int left = 0;
        for(int right = 0; right < n; right++)
        {
            char ch = txt.charAt(right);
            hm.put(ch, hm.getOrDefault(ch,0)-1);
            if(hm.get(ch) == 0)
                hm.remove(ch);
            if(right-left+1 > m)
            {
                char ch1 = txt.charAt(left);
                hm.put(ch1, hm.getOrDefault(ch1,0)+1);
                if(hm.get(ch1) == 0)
                    hm.remove(ch1);
                left++;
            }
            if(right-left+1 == m && hm.isEmpty())
                count++;
        }
        return count;
    }
}
