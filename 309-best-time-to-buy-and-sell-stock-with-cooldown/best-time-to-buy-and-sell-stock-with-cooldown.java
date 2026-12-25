class Solution {
    int t[][];
    int dp(int []prices, int n,int fg)
    {
        if(n<=0)
            return 0;
        if(n==1)
                return (fg==1) ? -prices[n-1] :0;
        if(t[n][fg]!=-1)
        return t[n][fg];
        if(fg==0)
            return t[n][fg]=Math.max(prices[n-1]+dp(prices,n-1,1-fg),dp(prices,n-1,fg));

        return t[n][fg]=Math.max(-prices[n-1]+dp(prices,n-2,1-fg),dp(prices,n-1,fg));
    }
    public int maxProfit(int[] prices) {
        int n=prices.length;
        t= new int[n+1][3];
        for(int i=0;i<=n;i++)
        {
            for(int j=0;j<3;j++)
            t[i][j]=-1;
        }
        return dp(prices,n,0);
    }
}