class Solution {
    public int findMin(int[] nums) {
        int low=0;
        int high=nums.length-1;
        int ans=Integer.MAX_VALUE;
        int mid;
        while(low<=high)
        {
            mid=low+(high-low)/2;
            if(nums[low]<=nums[mid])
            {
                ans=Math.min(ans,nums[low]);
                low=mid+1;
            }
            else
            {
                ans=Math.min(ans,nums[mid]);
                high=mid;
            }
        }
        return ans;
    }
}