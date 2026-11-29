class Solution {
    public boolean isSameAfterReversals(int num) {
        int b=num,rev=0;
        while(b!=0)
        {
            rev=rev*10+ b%10;
            b/=10;
        }
        while(rev!=0)
        {
            b=b*10 + rev%10;
            rev/=10;
        }
        if(b==num)
        return true;
        else
        return false;
    }
}