class LRUCache {

    class ListNode{
        int key;
        int value;
        ListNode prev;
        ListNode next;

        ListNode(int key, int value){
            this.key = key;
            this.value = value;            
        }
    }    

    int capacity;
    int size = 0;
    
    ListNode head = null;
    ListNode tail = null;
    HashMap<Integer, ListNode> keyToNodeMap;


    public LRUCache(int capacity) {        
        this.capacity = capacity;
        keyToNodeMap = new HashMap<>(this.capacity);
    }

    public ListNode findAndMoveToTail(int key){
        if(this.keyToNodeMap.containsKey(key)){
           ListNode curr = keyToNodeMap.get(key);
           if(curr != tail){
             if(curr == head){
                ListNode temp = curr.next;
                temp.prev = null;
                head = temp;                
             }else{
                curr.prev.next = curr.next;
                curr.next.prev = curr.prev;
             }
             tail.next =  curr;
             curr.prev = tail;
             curr.next = null;
             tail = curr; 
           }
           return curr;
        }
        return null;
    }
    
    public int get(int key) {
        ListNode node = findAndMoveToTail(key);
        if(node != null){
            return node.value; 
        }
        return -1;
    }
    
    public void put(int key, int value) { 
       ListNode node = findAndMoveToTail(key);
       if(node != null){
          node.value = value;
          return;           
       }
       ListNode newNode = new ListNode(key, value);
       if(size == capacity){
          keyToNodeMap.remove(head.key);
          head = head.next;
          if(head != null){
            head.prev = null;
            tail.next = newNode;  
            newNode.prev = tail;
            tail = newNode; 
          }else{
            head = newNode;
            tail = newNode;
          }                    
       }else{
          if(head == null){
            head = newNode;
            tail = newNode;            
          }else{
            tail.next = newNode;  
            newNode.prev = tail;
            tail = newNode;
          }          
          size++;        
       }
       keyToNodeMap.put(key, newNode);
    }
}
