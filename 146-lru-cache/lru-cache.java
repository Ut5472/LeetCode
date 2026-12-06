
class ListNode {
    int val;
    int key;
    ListNode prev;
    ListNode next;

    ListNode() {}

    ListNode(int key, int val) {
        this.val = val;
        this.key = key;
    }

    ListNode(int val, ListNode prev, ListNode next, int key) {
        this.val = val;
        this.prev = prev;
        this.next = next;
        this.key = key;
    }
}

class LRUCache {

    private int capacity;
    ListNode head;
    int currentSize;
    ListNode last;
    Map<Integer, ListNode> map;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        currentSize = 0;
        map = new HashMap<>();
    }

    public int get(int key) {
        ListNode getNode = map.get(key);

        if (getNode == null) {
            return -1;
        }

        // If already at the head, no movement required.
        if (getNode == head) {
            return head.val;
        }

        // Save previous and next nodes.
        ListNode prevNode = getNode.prev;
        ListNode nextNode = getNode.next;

        // 1. Detach the accessed node from its current position.
        if (prevNode != null) {
            prevNode.next = nextNode;
        }

        if (nextNode != null) {
            nextNode.prev = prevNode;
        }

        // 2. If the accessed node was the LRU node,
        // update last to its previous node.
        if (getNode == last) {
            last = prevNode;
        }

        // 3. Insert accessed node before the current head.
        getNode.prev = null;
        getNode.next = head;
        head.prev = getNode;

        // 4. Update head reference.
        head = getNode;

        return getNode.val;
    }

    public void put(int key, int value) {

        // ADD: Handle an existing key.
        // Don't create duplicate nodes for the same key.
        if (map.containsKey(key)) {
            ListNode existingNode = map.get(key);

            // Update its value.
            existingNode.val = value;

            // Move it to the MRU position.
            get(key);

            return;
        }

        // Create the new node.
        ListNode newNode = new ListNode(key, value);

        if (head == null) {

            // First node: both head and last point to it.
            head = newNode;
            last = newNode;

        } else {

            // ADD: Insert BEFORE the existing head,
            // not after it.

            newNode.next = head;  // New node points to old head.
            head.prev = newNode;  // Old head points back to new node.

            head = newNode;       // Update head to new node.
        }

        // ADD: Map must store the newly created node,
        // not the previous head.
        map.put(key, newNode);

        currentSize++;

        // Evict LRU when capacity is exceeded.
        if (currentSize > capacity) {

            // ADD: Save the LRU node before removing it.
            ListNode nodeToRemove = last;

            // Move last to the previous node.
            last = last.prev;

            // ADD: Disconnect the new last node.
            if (last != null) {
                last.next = null;
            }

            // ADD: Handle capacity = 0 / empty list.
            else {
                head = null;
            }

            // ADD: Remove evicted key from HashMap.
            map.remove(nodeToRemove.key);

            currentSize--;
        }
    }
}
