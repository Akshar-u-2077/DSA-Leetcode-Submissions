class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            set.add(nums[i]);
        }
        int count=1;
        int maxcount=0;
        for(int ele:set)
        {
            if(!set.contains(ele-1))
            {
                
                while(set.contains(ele+1))
                {
                    count++;
                    ele++;
                }
                maxcount=Math.max(count,maxcount);
                count=1;
            }
        }
        return maxcount;


        
    }
}