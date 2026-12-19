class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ans="";
        for(int i=0;i<words.length;i++)
        {
            if(ans==s)
            {
                break;
            }
            if(ans.length()<s.length() && ans!=s)
            {
                ans=ans+words[i];
            }
            else if(ans.length()>s.length() && ans!=s)
            {
                break;
            }
        }
        System.out.println(ans);
        return ans.equals(s)?true:false;
    }
    
}