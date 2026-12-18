class Solution {
    public int smallestSubstring(String s) {

        int left = 0, right = 0;
        int ans = Integer.MAX_VALUE;

        int count0 = 0, count1 = 0, count2 = 0;

        while (right < s.length()) {

            char ch = s.charAt(right);

            if (ch == '0')
                count0++;
            else if (ch == '1')
                count1++;
            else
                count2++;

            while (count0 > 0 && count1 > 0 && count2 > 0) {

                ans = Math.min(ans, right - left + 1);

                char ch1 = s.charAt(left);

                if (ch1 == '0')
                    count0--;
                else if (ch1 == '1')
                    count1--;
                else
                    count2--;

                left++;
            }

            right++;
        }

        if (ans == Integer.MAX_VALUE)
            return -1;

        return ans;
    }
}