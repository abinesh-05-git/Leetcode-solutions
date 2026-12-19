class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String S = String.join("",words);
        if(s.length() > S.length()) return false;
        for(int i = 0;i< s.length();i++){
            if(s.charAt(i) != S.charAt(i)) return false;
        }
        int len = 0;
        for(String word:words){
            len+=word.length();
            if(len == s.length())   return true;
            if(len > s.length())    return false;
        }
        return true;

    }
}
