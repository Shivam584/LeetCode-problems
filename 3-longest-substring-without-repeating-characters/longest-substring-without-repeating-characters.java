class Solution {
    public int lengthOfLongestSubstring(String s) {
      boolean ch[]= new boolean[256];
      int n=s.length();
      int i=0,j=0,ans=0;
      while(j<n)
      {
        if(ch[s.charAt(j)])
        {
            while(i<j && ch[s.charAt(j)])
            {
                ch[s.charAt(i)]=false;
                i++;
            }
        }
        ch[s.charAt(j)]=true;

        ans=Math.max(j-i+1,ans);
        j++;
      }  
      return ans;
    }
}