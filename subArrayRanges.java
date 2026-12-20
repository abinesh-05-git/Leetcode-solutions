class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        long minsum = 0;
        for(int i = 0;i<=n;i++){
            while(!st.isEmpty() && (i==n || nums[st.peek()]< nums[i])){
                int mid = st.pop();
                int left = st.isEmpty()? -1:st.peek();
                int right = i;
                minsum += (long) nums[mid]*(mid-left)*(mid-right);
            }
            if(i<n) st.push(i);
        }
        long maxsum = 0;
        for(int i = 0;i<=n;i++){
            while(!st.isEmpty() && (i==n || nums[st.peek()]> nums[i])){
                int mid = st.pop();
                int left = st.isEmpty()? -1:st.peek();
                int right = i;
                maxsum += (long) nums[mid]*(mid-left)*(mid-right);
            }
            if(i<n) st.push(i);
        }
        return maxsum - minsum;

        
    }
}
