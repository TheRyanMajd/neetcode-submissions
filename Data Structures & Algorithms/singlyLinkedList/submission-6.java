class LinkedList {
    private Node head;
    private Node tail;
    public LinkedList() {
        head = null;
        tail = null;
    }

     public int get(int index) {
        if (index < 0) return -1;
        Node curr = head;

        for (int i = 0; i < index && curr != null; i++) {
            curr = curr.next;
        }

        return curr == null ? -1 : curr.value;
    }


    public void insertHead(int val) {
        Node newNode = new Node();
        newNode.value = val;
        if (head == null) {
            tail = newNode;
        }
        newNode.next = head;
        head = newNode;
        
    }

    public void insertTail(int val) {
        Node newNode = new Node();
        newNode.value = val;
        if (head == null && tail == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public boolean remove(int index) {
        if (head == null || index < 0) return false;
        if (index == 0) {
            head = head.next;
            return true;
        }
        Node cur = head;
        for (int i = 0; i < index -1 && cur.next != null; i++) {
            cur = cur.next;
        } // for
        if (cur.next == null) {
            // Remove the ith node
            return false;
        } else if (cur.next == tail) {
            tail = cur;
        }
        cur.next = cur.next.next;
        return true;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> array = new ArrayList();
        Node curr = head;
        while (curr != null) {
            array.add(curr.value);
            curr = curr.next;
        }
        return array;
    }
}

class Node {
        int value;
        Node next;
    public Node() {
    }
    public Node(int value, Node next) {
        this.value = value;
        this.next = next;
    }

}
