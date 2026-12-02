class Solution {
    private static final int MOD = 1_000_000_007;
    public int nthMagicalNumber(int n, int a, int b) {
    long lcm = (long) a/gcd(a,b)*b;
        long left = Math.min(a, b);
        long right = (long) n*Math.min(a, b);
        while(left<right){
            long mid = left+(right-left)/2;
            long count = (mid/a)+(mid/b)-(mid/lcm);
            if(count<n){
                left = mid+1;
            }
            else{
                right = mid;
            }
        }
        return (int)(left%MOD);
    }
    private int gcd(int x, int y){
        while(y !=0){
            int temp = x%y;
            x = y;
            y = temp;
        }
        return x;   
    }
}