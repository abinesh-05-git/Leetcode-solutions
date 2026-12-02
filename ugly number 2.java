class Solution {
    public int nthUglyNumber(int n) {
      int[] ugly = new int[n];
      ugly[0] = 1;
      int i2 = 0,i3 = 0,i5 = 0;
      for(int i = 1;i<n;i++){
        int a = ugly[i2]*2;
        int b = ugly[i3]*3;
        int c = ugly[i5]*5;
        int min = Math.min(a, Math.min(b,c));
        ugly[i] = min;
        if(min == a)    i2++;
        if(min == b)    i3++;
        if(min == c)    i5++;
      }
      return ugly[n-1];
    }
}
