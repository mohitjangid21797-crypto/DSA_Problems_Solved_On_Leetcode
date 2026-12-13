class Solution {
    public int reverse(int x) {
        int num = Math.abs(x);
        int r = 0 , ans = 0;
        if(x<=Integer.MAX_VALUE&&x>=Integer.MIN_VALUE){
            while(num!=0){
            r = num%10;
            num/=10;
        if(ans>Integer.MAX_VALUE/10||ans<Integer.MIN_VALUE/10)
        return 0;
            ans = ans*10 + r;
        }
            if(x<0)
        return ans*-1;
        else
        return ans;
        }
        return 0;
       
    }
}