class Solution {
    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
        for(int i = 0;i<n;i++){
            if(st.empty())  st.push(s.charAt(i));
            else{
                char a1 = st.peek();
                char a2 = s.charAt(i);
                int dif = Math.abs(a1 - a2);
                if(dif == 1 || dif == 25)   st.pop();
                else    st.push(s.charAt(i));
            }
        }
        StringBuilder ans = new StringBuilder();
        for(char ch : st){
            ans.append(ch);
        }
        return ans.toString();

    }
}
