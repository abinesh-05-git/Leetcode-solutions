class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if(n == 1)    return 0;
        int index = 0;
        long dif = Long.MAX_VALUE;
        long[] prefix = new long[n];
        long sum = 0;
        for(int i = 0;i<n;i++){
           sum+=nums[i];
           prefix[i] = sum;
        }
        for(int i = 0;i<n;i++){
           long leftAvg = prefix[i] / (i + 1);
           long rightAvg = 0;
           if (i != n - 1) {
                rightAvg = (prefix[n - 1] - prefix[i]) / (n - i - 1);
            }
            long diff = Math.abs(leftAvg - rightAvg);
            if(diff == 0)   return i;
            if(diff<dif){
                dif = diff;
                index = i;
           }
        }
        return index;
    }
}
