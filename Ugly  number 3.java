class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
      long A = a,B = b,C = c;
      long ab = lcm(A,B);
      long bc = lcm(B,C);
      long ac = lcm(A,C);
      long abc = lcm(ab,c);
      long low = 1,high = 2000000000L;
      while(low<high){
        long mid = low + (high - low)/2;
        long count = mid /A + mid / B + mid / C - mid / ab - mid / bc - mid / ac + mid / abc;
        if(count >= n)  high = mid;
        else    low = mid +1;
      }
      return (int) low;
    }
    private long gcd(long x, long y){
        return y == 0? x:gcd(y,x%y);
    }
    private long lcm(long x,long y){
        return x/gcd(x,y)*y;
    }
}
