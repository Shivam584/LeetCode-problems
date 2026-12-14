class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,List<Integer>> mp =new HashMap<>();
        List<Integer> ls;
        for(int i=0;i<nums.length;i++){
            ls=mp.get(nums[i]);
            if(ls==null)
                ls= new ArrayList<Integer>();
            ls.add(i);
            mp.put(nums[i],ls);
        }
        int x=0;
        int ans[]={-1,-1};
        for( Map.Entry<Integer,List<Integer>> l : mp.entrySet())
        {
            x=target-l.getKey();
            ls= l.getValue();
            if(mp.containsKey(x))
            {
                ans[0]=ls.get(0);
            if(x!=l.getKey())
                ans[1]=mp.get(x).get(0);
            else if (ls.size()>1)
                ans[1]=ls.get(1);
            else
                continue;
            break;
            }
        }
        return ans;
    }
}