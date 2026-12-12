class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long a = nums[0];
        long b = nums[1];
        long y = nums[n-2];
        long z = nums[n-1];
        long prod1 = a*b;
        long prod2= -(prod1);
        long prod3 = y*z;
        long prod4 = a*z;
        if(prod1 == 0 && prod3 == 0 && prod4 == 0)   return 0;
        if(prod1 < 0)   prod1 = -prod1;
        if(prod3 < 0)   prod3 = -prod3;
        if(prod4 < 0)   prod4 = -prod4;
        long max = (prod1>prod3)?((prod1>prod4)?prod1:prod4):((prod3>prod4)?prod3:prod4);
        return max*100000;
    }
}
