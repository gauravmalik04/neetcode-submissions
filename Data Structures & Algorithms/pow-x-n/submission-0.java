class Solution {
    public double myPow(double x, int n) {
        long N = n;
        double answer = power(x,N);
        if(N<0) return 1.0/answer;
        return answer;
    }
    public double power(double x, long n){
        if(n==0) return 1.0;
        double halfPower = power(x,n/2);
        double halfPowerSq = halfPower*halfPower;
        if(n%2!=0) return x*halfPowerSq;
        return halfPowerSq;
    }
}
