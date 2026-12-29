class Solution {
    void dp(int []c,int t,int n,List<Integer> temp,List<List<Integer>> ls)
    {
         if(t==0)
            {
                ls.add(new ArrayList<Integer>(temp));
                return ;
            }        
        if(n<=0)
            return;
        
        if(c[n-1]<=t)
        {
            temp.add(c[n-1]);
            dp(c,t-c[n-1],n,temp,ls);
            temp.remove(temp.size()-1);
        }
        dp(c,t,n-1,temp,ls);
    }   

    public List<List<Integer>> combinationSum(int[] c, int target) {
        int n=c.length;
        List<List<Integer>> ls =new ArrayList<>();
        List<Integer> temp =new ArrayList<>();
         dp(c,target,n,temp,ls);
        return ls;
    }
}