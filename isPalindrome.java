class Solution {
    private boolean checkpalindrome(String s){
        int left = 0;
        int right = s.length()-1;
        while(left <= right){
            if(s.charAt(left) != s.charAt(right))   return false;
            left++;
            right--;
        }
        return true;
    }
    public boolean isPalindrome(String s) {
        StringBuilder str = new StringBuilder();
        int n = s.length();
        for(int i = 0;i<n;i++){
            char ch = s.charAt(i);
            if(ch >= 'A' && ch <= 'Z'){
                str.append(Character.toLowerCase(ch));
            }
            else if(ch >= 'a' && ch <='z' || ch >='0' && ch <= '9'){
                str.append(ch);
            }
        }
        return checkpalindrome(str.toString());

    }
}
