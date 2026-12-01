class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        
        if(numRows==0)
        {
            return ans;
        }
        List<Integer> temp = new ArrayList<>();
        temp.add(1);
        ans.add(temp);
        for(int i=1;i<numRows;i++)
        {
            List<Integer> prevRow = ans.get(i-1);
            List<Integer> list = new ArrayList<>();
            list.add(1);
            for(int j=1;j<i;j++)
            {
                list.add(prevRow.get(j-1) + prevRow.get(j));
            }
            list.add(1);
            ans.add(list);
        }
        return ans;
        
}
}