class Solution {
    public int maxDepth(String s) {
        int ans=0;
        int maxcount=0;
        for(char ch:s.toCharArray())
        {
            if(ch=='(')
            {
                ans++;
                maxcount=Math.max(ans,maxcount);
            }
            else if(ch==')')
            {
                ans--;
            }
        }
        return maxcount;
    }
}