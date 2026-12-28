class LRUCache {
    int c;
    LinkedHashMap<Integer,Integer> lhmp;
    public LRUCache(int capacity) {
        c=capacity;
        lhmp = new LinkedHashMap<>(capacity,0.75f,true);
    }
    
    public int get(int key) {
        return lhmp.getOrDefault(key,-1);
    }
    
    public void put(int key, int value) {
            lhmp.put(key,value);
            if(lhmp.size()>c)
                lhmp.remove(lhmp.keySet().iterator().next());
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */