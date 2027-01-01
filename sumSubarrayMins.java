
class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        long sum = 0;
        int mod = 1000000007;
        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() && (i == n || arr[st.peek()] >= arr[i])) {
                int mid = st.pop();
                int left;
                if (st.isEmpty()) {
                    left = -1;
                } else {
                    left = st.peek();
                }
                int right = i;
                long leftCount = mid - left;
                long rightCount = right - mid;
                sum = (sum + (leftCount * rightCount * arr[mid]) % mod) % mod;
            }
            st.push(i);
        }

        return (int) sum;
    }
}
