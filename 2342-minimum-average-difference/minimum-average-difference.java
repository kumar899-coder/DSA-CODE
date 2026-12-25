class Solution {
    public int minimumAverageDifference(int[] nums) {
        int ans=0;
        long t=0,l=0,big=Long.MAX_VALUE;
        for(int x:nums)
            t+=x;
            for(int i=0;i<nums.length;i++)
            {
                l+=nums[i];
                long dif=Math.abs(l/(i+1)-(t-l)/Math.max(nums.length-i-1,1));
                if(dif<big)
                {
                    big=dif;
                    ans=i;
                }
            }
        return ans;
    }
}