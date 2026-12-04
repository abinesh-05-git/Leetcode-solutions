class Solution {
    public int firstMatchingIndex(String s) {
       int left = 0;
       int right = s.length()-1;
       int min = Integer.MAX_VALUE;
       while(left<=right){
            if(s.charAt(left) == s.charAt(right)){
                min = Math.min(min,left);
            }
            left++;
            right--;
       }
       if(min == Integer.MAX_VALUE) return -1; 
       return min;
    }
}
