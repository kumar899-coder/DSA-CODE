class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int x:nums)
        {
            set.add(x);
        }
        int maxl=0;
        for(int x:set)
        {
            if(!set.contains(x-1))
            {
                int y=x;
                int count=0;
                while(set.contains(y))
                {
                    y++;
                    count++;
                }
                maxl=Math.max(maxl,count);
                
            }
        }
    
    return maxl;}
}