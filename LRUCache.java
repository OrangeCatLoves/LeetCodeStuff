class LRUCache {

    HashMap<Integer, Node> map = new HashMap<>();
    private int capacity;
    private Node head;
    private Node back;
    private static class Node {
        int key;
        int value;
        Node next;
        Node prev;

        Node (int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    public LRUCache(int capacity) {
        this.capacity = capacity;
    }
    
    public int get(int key) { // O(1)
        if (map.containsKey(key)) {
            Node curr = map.get(key);
            Node currPrev = curr.prev;
            Node currNext = curr.next;
            if (currPrev != null && currNext != null) {
                currPrev.next = currNext;
                currNext.prev = currPrev;
                curr.prev = null;
                curr.next = this.head;
                this.head.prev = curr;
                this.head = curr;
                return map.get(key).value;
            } else if (currPrev != null && currNext == null) {
                this.back = currPrev;
                currPrev.next = null;
                curr.prev = null;
                curr.next = this.head;
                this.head.prev = curr;
                this.head = curr;
                return map.get(key).value;
            } else if (currPrev == null && currNext != null) {
                // Don't need to do anything because you're already the head;
                return map.get(key).value;
            } else {
                return map.get(key).value;
            }
        } else {
            return -1;
        }
    }
    
    public void put(int key, int value) {
        if (map.containsKey(key)) { // The key exists and we just do a replacement for the value
            Node curr = map.get(key);
            Node currPrev = curr.prev;
            Node currNext = curr.next;
            if (currPrev != null && currNext != null) {
                currPrev.next = currNext;
                currNext.prev = currPrev;
                curr.prev = null;
                curr.next = this.head;
                this.head.prev = curr;
                this.head = curr;
                this.head.value = value;
                map.replace(key, this.head);
            } else if (currPrev != null && currNext == null) {
                currPrev.next = null;
                curr.prev = null;
                this.back = currPrev;
                curr.next = this.head;
                this.head.prev = curr;
                this.head = curr;
                this.head.value = value;
                map.replace(key, this.head);
            } else if (currPrev == null && currNext != null) {
                this.head.value = value;
                map.replace(key, this.head);
            } else {
                this.head.value = value;
                map.replace(key, this.head);
            }
            
        } else if (!map.containsKey(key) && map.size() < this.capacity) { // Key don't exist but still got capacity
            if (this.head == null) {
                this.head = new Node(key, value);
                this.back = this.head;
                map.put(key, this.head);
            } else {
                Node newNode = new Node(key, value);
                newNode.next = this.head;
                this.head.prev = newNode;
                this.head = newNode;
                map.put(key, this.head);
            }
        } else if (!map.containsKey(key) && map.size() >= this.capacity) { // Key don't exist and no capacity so evict LRU
            // Detach the LRU node
            Node currLRUNode = this.back;
            if (this.head != this.back) {
                this.back = currLRUNode.prev;
            } else { // If head and back is equals to each other and I need to evict, I need to reset both of them
                this.head = null;
                this.back = null;
            }
            this.map.remove(currLRUNode.key);
            if (currLRUNode.prev != null) {
                currLRUNode.prev.next = null;
                currLRUNode.prev = null;
            }
            // Place the new node at the front
            Node newNode = new Node(key, value);
            if (this.head != null) {
                newNode.next = this.head;
                this.head.prev = newNode;
                this.head = newNode;
                map.put(key, this.head);
            } else if (this.head == null) {
                this.head = newNode;
                this.back = this.head;
                map.put(key, this.head);
            }
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
