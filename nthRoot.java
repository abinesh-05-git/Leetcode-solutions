class Solution {
    public int nthRoot(int n, int m) {
        // code here
        if(m == 0)  return 0;
        int low = 1;
        int high = m;
        while(low <= high){
            int mid = low + (high - low)/2;
            long pow = 1;
            for(int i = 0;i<n;i++){
                pow*=mid;
            }
            if(pow == m)  return mid;
            else if(pow > m)  high = mid - 1;
            else    low = mid+1;
        }
        return -1;
        
    }
}
