class Solution {

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        PriorityQueue<int []> pq= new PriorityQueue<>((int a[],int b[])->{
            return Integer.compare(a[1],b[1]);
        });
        int d[][]= new int[n][k+2];
        for(int i=0;i<n;i++)
            Arrays.fill(d[i],100_00_000);
        d[src][0]=0;
        Map<Integer,List<int[]>> mp= new HashMap<>();
        for(int i=0;i<n;i++)
        {
            mp.put(i,new ArrayList<int[]>());
        }
        for(int []l : flights)
        {
            List<int[]> val= mp.get(l[0]);
            val.add(new int[]{l[1],l[2]});
            mp.put(l[0],val);
        }
        pq.offer( new int[]{src,0,0});
        while(!pq.isEmpty())
        {
            int c[]= pq.poll();
            int city=c[0];
            int cost=c[1];
            int stop=c[2];
            if(city==dst)
                return cost;
            if(stop>k)
                continue;
            for(int []s : mp.get(city))
            {
                int nextCity=s[0];
                int newCost= cost+s[1];
                if(newCost<d[nextCity][stop+1])
                {
                    d[nextCity][stop+1]=newCost;
                    pq.offer(new int[]{s[0],newCost,stop+1});
                }
            }
        }

        return -1;
    }
}