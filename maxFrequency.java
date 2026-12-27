class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int n = nums.length;
        int left = 0;
        long sum = 0;
        long max = 1;
        for(int right = 0;right < n;right++){
            sum+=nums[right];
            while((long)nums[right]*(right - left +1) - sum>k){
                sum-=nums[left];
                left++;
            }
            max = Math.max(max,right - left+1);
        }
        return  (int)max;
    }
}
