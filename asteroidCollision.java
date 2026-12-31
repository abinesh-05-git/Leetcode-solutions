class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;
        Stack<Integer> st = new Stack<>();
        for(int curr:asteroids){
            if(st.isEmpty() || curr >0){
                st.push(curr);
                continue;
            }    
            if(curr < 0){
                while(!st.isEmpty() && st.peek()>0 && Math.abs(curr) > st.peek()){
                    st.pop();
                }
                if(!st.isEmpty() && st.peek() == Math.abs(curr)){
                    st.pop();
                }
                else if(st.isEmpty() || st.peek() < 0)    st.push(curr);
            }
        }
        int[] res = new int[st.size()];
        for(int i =st.size() - 1;i>=0;i--){
            res[i] = st.pop();
        }
        return res;
    }
}
