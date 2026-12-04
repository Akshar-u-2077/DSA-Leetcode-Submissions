class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum=0;
        int count=0;
        map.put(0,1);
        int prefix=0;
        for(int num:nums)
        {
            prefix+=num;
            int target=prefix-k;
            if(map.containsKey(target))
            {
                count+=map.get(target);
            }
            map.put(prefix,map.getOrDefault(prefix,0)+1);

        }
        return count;
    }
}