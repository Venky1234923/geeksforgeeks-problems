
class Solution {
    long atMost(String s, int k) {
        if(k < 0) {
            return 0;
        }
        int l = 0;
        int count = 0;
        long ans = 0;
        for(int r = 0; r < s.length(); r++) {
            if(s.charAt(r) == '1') {
                count++;
            }
            while(count > k) {

                if(s.charAt(l) == '1') {
                    count--;
                }

                l++;
            }

            ans = ans + (r - l + 1);
        }
        return ans;
    }
    public int KOneSubstr(String s, int k) {
        return (int)(atMost(s, k) - atMost(s, k - 1));
    }
}
