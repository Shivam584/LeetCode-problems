class Solution {
    public int[] findOrder(int nums, int[][] prq) {
        Deque<Integer> dq= new ArrayDeque<Integer>();
        int inD[]= new int[nums];
        List<Integer> ans=new ArrayList<>();
        int l=0;
        List<List<Integer>> ls = new ArrayList<List<Integer>>();
        for(int i=0;i<nums;i++)
            ls.add(new ArrayList<>());
        for(int pr[] : prq)
        {
            ls.get(pr[1]).add(pr[0]);
            inD[pr[0]]++;
        }
        for(int i=0;i<nums;i++)
            if(inD[i]==0)
                dq.addLast(i);

        while(!dq.isEmpty())
        {
            int node=dq.pollFirst();
            for(int nb : ls.get(node))
            {
                inD[nb]--;
                if(inD[nb]==0)
                    dq.addLast(nb);
            }
            ans.add(node);
        }
        
        return (ans.size()!=nums)? new int[0] :ans.stream().mapToInt(Integer::intValue).toArray() ;
    }
}