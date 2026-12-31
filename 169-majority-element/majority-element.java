class Solution {
    public int majorityElement(int[] nums) {
        
        int candidate=0;
        int count=0;
        for(int i:nums)
        {
            if(count==0)
            {
                candidate=i;
                count=1;
            }
            else
            {
                if(i==candidate)
                {
                    count++;
                }
                else
                {
                    count--;
                }
            }
        }
        int count2=0;
        for(int i:nums)
        {
            if(i==candidate)
            {
                count2++;
            }
        }

        if(count2>nums.length/2)
        {
            return candidate;
        }
        return -1;
    }
}