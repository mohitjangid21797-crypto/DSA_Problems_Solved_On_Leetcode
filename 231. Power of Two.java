class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n<=Integer.MAX_VALUE&&n>=Integer.MIN_VALUE){
            if(n==0)
            return false;
             while(n%2==0){
                n/=2;
             }
             if(n==1)
             return true;
             else
             return false;
        }
        else
        return false;
    }
}