class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        int cnt = 0;
        if(s.length() == 1)     return false; 
        for(int i =0;i<s.length();i++)
        {
            char a = s.charAt(i);
            if(a=='(' || a=='[' || a=='{')
            {
                st.push(a);
                cnt+=1;
            }
            else{
                if(st.isEmpty())  return false;
            }
            if(a == ')' && st.pop() == '(')    cnt-=1;
            else if(a == ']' && st.pop() == '[')    cnt-=1;
            else if(a == '}' && st.pop() == '{')    cnt-=1;
        }
        return cnt == 0;
    }
}
