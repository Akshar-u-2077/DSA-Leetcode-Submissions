class Solution {
    public int missingNumber(int[] nums) {
        int Esum=0;
        int sum=0;
        for(int i:nums)
        {
            sum+=i;
        }
        Esum=(nums.length*(nums.length+1)/2);
        return Math.abs(Esum-sum);
    }
}