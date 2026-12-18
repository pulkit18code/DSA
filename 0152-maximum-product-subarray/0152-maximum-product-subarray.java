class Solution {
    public int maxProduct(int[] nums) 
    {
        int pre =1, suff= 1;
        int maxsum= Integer.MIN_VALUE;
        for(int i =0; i<nums.length; i++)
        {
            if(pre==0)
                pre = 1;
            if(suff==0)
                suff = 1;
            pre= pre * nums[i];
            suff= suff * nums[nums.length-i-1];
            maxsum= Math.max(maxsum, Math.max(pre,suff));
        }
        return maxsum;
    }
}