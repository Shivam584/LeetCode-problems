class Solution {
    public int jump(int[] nums) {
        int jp=0;
        int n=nums.length;
        int f=0,max_d=0;
        for(int i=0;i<n-1;i++)
        {
            max_d= Math.max(max_d, nums[i]+i);
            if(i==f)
            {
                f=max_d;
                jp++;
            }
        } 

        return jp;
    }
}