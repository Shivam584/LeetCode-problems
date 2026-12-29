class Solution {
    boolean calc(int w[],int n,int midW,int d)
    {
        int ed=0,s=0;
        for(int i=0;i<n;i++)
        {
            if(s+w[i]>midW)
            {
                ed++;
                s=w[i];
            }
            else
                s+=w[i];
            
        }
        if(s>0)
            ed++;
        return d>=ed;
    }
    public int shipWithinDays(int[] w, int days) {
        int minW=w[0],maxW=w[0];
        int n=w.length;
        int ans=minW;
        for(int i=1;i<n;i++)
            {
                minW=Math.max(minW,w[i]);
                maxW=maxW+w[i];
            }
        
        while(minW<=maxW)
        {
            int midW=minW+(maxW-minW)/2;
            if(calc(w,n,midW,days))
            {
                ans=midW;
                maxW=midW-1;
            }
            else
                minW=midW+1;
        }
            return ans;
    }
}