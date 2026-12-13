class Solution {
    public String replaceDigits(String s) {
        StringBuilder st = new StringBuilder();
        for(int i = 0;i<s.length();i++){
           char ch = s.charAt(i);
           if(Character.isDigit(ch)){
            int num = ch - '0';
            char letter = (char)(s.charAt(i-1) + num);
            st.append(letter);
           }
           else st.append(ch);
        }
        return st.toString();
    }
}
