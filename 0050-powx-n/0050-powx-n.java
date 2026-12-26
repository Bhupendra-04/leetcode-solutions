class Solution {
    static double fastpower(double x,int n){
        if(n==0)    return 1;
        if(n==1)    return x;
        double smaller=fastpower(x,n/2);
        if(n%2==0){
            return smaller*smaller;
        }else{
            return smaller*smaller*x;
        }

    }
    public double myPow(double x, int n) {
       if(n>=0){
          return fastpower(x,n);
       }else{
        return 1/fastpower(x,n);
       }
    }
}