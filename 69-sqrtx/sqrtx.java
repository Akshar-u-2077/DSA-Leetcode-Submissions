class Solution {
    public int mySqrt(int x) {
        int low=1;
        int high=x;
        int res=0;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            long sqr = (long)mid*mid;
            if(sqr<x)
            {
                res=mid;
                low=mid+1;
            }
            else if(sqr>x)
            {
                high=mid-1;
            }
            else if(sqr==x)
            {
                return mid;
            }
            
        }
        return res;
    }
}