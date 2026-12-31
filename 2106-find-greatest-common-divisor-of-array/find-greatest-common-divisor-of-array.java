class Solution {
    public int findGCD(int[] nums) {
        int min=nums[0],max=nums[0],f=0,i;
        for(i=0; i<nums.length; i++)
        {
            if(nums[i]>max)
                max=nums[i];
            if(nums[i]<min)
                min=nums[i];
        }
        for(i=1; i<=min; i++)
        {
            if(min%i==0 && max%i==0)
                f=i;
        }
        return f;
    }
}