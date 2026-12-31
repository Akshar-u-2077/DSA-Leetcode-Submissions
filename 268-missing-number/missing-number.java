class Solution {
    public int missingNumber(int[] nums) {
        int Esum=0;
        int sum=0;
        for(int i:nums)
        {
            sum+=i;
        }
        for(int i=0;i<=nums.length;i++)
        {
            Esum+=i;
        }
        return Math.abs(Esum-sum);
    }
}