class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            if(i%2==0)
            {
                sb.append(s.charAt(i));
            }
            else if(i%2!=0)
            {
                char ch = sb.charAt(sb.length()-1);
                char nextChar = (char)(ch + (s.charAt(i)-'0'));
                sb.append(nextChar);
            }
        }
        return sb.toString();
    }
}