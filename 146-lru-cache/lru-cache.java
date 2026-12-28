class Node
{
    int a; 
    int val;
    Node next;
    Node prv;
    Node(int a,int val)
    {
        this.a=a;
        this.val=val;
        next=prv=null;
    }
    Node(int a, Node p, Node n)
    {
        this.a=a;
        next=n;
        prv=p;
    }
    
}

class DoubleLinkedList
{
    Node head;
    Node tail;

   DoubleLinkedList(Node n)
   {
    head=tail=n;
   } 


}
class LRUCache {
    int c;
    int l;
    HashMap<Integer,Node> mp;
    DoubleLinkedList dll = new DoubleLinkedList(null);
    public LRUCache(int capacity) {
        c=capacity;
        l=0;
        mp = new HashMap<>();
    }
    void add(Node n)
    {
        l++;
        mp.put(n.a, n);
        if(l==1)
            dll.head=dll.tail=n;
        else
        {
            dll.tail.next=n;
            n.prv=dll.tail;
            dll.tail=n;
        }
    }

    void remove(Node n)
    {
        l--;
        mp.remove(n.a);
        Node prv, nxt;
        prv=n.prv;
        nxt= n.next;
        n.prv=n.next=null;
        if(prv!=null)
            prv.next=nxt;
        if(nxt!=null)
            nxt.prv=prv;
        
        if(n==dll.head)
            dll.head=nxt;
        if(n==dll.tail)
            dll.tail=prv;
    }
    public int get(int key) {
        if(!mp.containsKey(key))
            return -1;
        Node n= mp.get(key);
        remove(n);
        add(n);
        return n.val;

    }
    
    public void put(int key, int value) {
           Node n=mp.getOrDefault(key,null);
           if(n==null)
           {
                n=new Node(key,value);
            if(l==c)
                    remove(mp.get(dll.head.a));
            add(n);
           }
           else
           {
            n.val=value;
            remove(n);
            add(n);
           }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */