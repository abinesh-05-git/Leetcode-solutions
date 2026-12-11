class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int left = 0, low = 0, cnt = 0;
        while (low < t.length()) {
            if (cnt < s.length() && 
                s.charAt(cnt) == t.charAt(low)) {
                cnt++;
            }
            if (left < s.length()) {
                cnt = Math.max(cnt, left + 1);

                if (s.charAt(left) == t.charAt(low)) {
                    left++;
                }
            }
            low++;
        }
        return cnt == s.length();
    }
}
