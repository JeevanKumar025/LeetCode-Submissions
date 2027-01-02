class Solution {
    public int divide(int dividend, int divisor) {
        if(dividend == Integer.MIN_VALUE && divisor == -1) return Integer.MAX_VALUE;
        boolean n = (dividend < 0)^(divisor < 0);
        long ans = 0;
        long l = Math.abs((long)dividend);
        long r = Math.abs((long)divisor);

        while(r <= l){
            long c = r;
            long mul = 1;
            while((c << 1) <= l){
                mul = mul << 1;
                c = c << 1;
            }
            l -= c;
            ans += mul;
        }
        if(n) ans = -ans;
        if(ans < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        if(ans > Integer.MAX_VALUE) return Integer.MAX_VALUE;
        return (int)ans;

    }
}