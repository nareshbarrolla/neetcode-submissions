class LRUCache {

    class ListNode{
        int key;
        int value;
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


    public LRUCache(int capacity) {        
        this.capacity = capacity;
    }

    public ListNode findAndMoveToTail(int key){
        ListNode curr = head;
        ListNode prev = null;
        while(curr != null){            
            if(curr.key == key){
                if(curr != tail){
                    if(curr == head){
                        head = curr.next;
                    }else{
                        prev.next = curr.next;
                    }
                    tail.next = curr;
                    tail = curr;
                    tail.next = null;
                }
                return curr;
            }
            prev = curr;
            curr = curr.next;
        }
        return null;
    }
    
    public int get(int key) {
        ListNode node = findAndMoveToTail(key);        
        if(node == null){
            return -1;
        }else{
            return node.value;
        }
    }
    
    public void put(int key, int value) { 
       ListNode node = findAndMoveToTail(key);
       if(node != null){
          node.value = value;
          return;           
       }
       ListNode newNode = new ListNode(key, value);
       if(size == capacity){
          head = head.next;
          size--;
       }
       if(head == null){
         head = newNode;
       } else{
         tail.next = newNode;
       } 
       tail = newNode;
       size++;     
    }
}
