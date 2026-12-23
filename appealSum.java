class Solution {
    public long appealSum(String s) {
        int[] appeal = new int[26];
        long curr = 0;
        long total = 0;
        for(int i = 1;i<=s.length();i++){
            int num = s.charAt(i-1)-'a';
            curr+=i-appeal[num];
            total+=curr;
            appeal[num] = i;
        }
        return total;
    }
}
