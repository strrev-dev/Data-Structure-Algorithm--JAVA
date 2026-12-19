public class LinkedLists {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public void addFirst(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return; /// step 1 create new node
        }
        newNode.next = head; // step 2 newnode next's will point to head of exisiting node
        head = newNode;
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public void add(int idx, int data) {
        int i = 0;
        if (idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;

        while (i < idx - 1) {
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;

    }

    public static int removeFirst() {
        if (size == 0) {
            System.out.println("List is empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    public static int removeLast() {
        if (size == 0) {
            System.out.println("List is empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }

        Node prev = head;
        for (int i = 0; i < size - 2; i++) {
            prev = prev.next;
        }

        int val = prev.next.data;
        prev.next = null;
        tail = prev; // keep tail pointing to the new last node
        size--;
        return val;
    }

    public static int iterativeSearch(int key) {
        Node temp = head;
        int i = 0;
        while (temp != null) {
            if (temp.data == key) { // key is found
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }
     public static int helper(Node head, int key){
        // base case
         if(head == null){
             return -1;
         }
         if(head.data == key){
             return 0;
         }
         //recursion step

         int idx = helper(head.next, key);
         if(idx == -1){
             return -1;
         }
         return idx+1 ;
     }
     public static int recSearch(int key){
        return helper(head, key);
     }


    public static Node head;
    public static Node tail;
    public static int size;

    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedLists ll = new LinkedLists();
//        ll.head = new Node(1);
//        ll.tail = new Node(2);  instead of this we will create the method for adding removing data
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(3);
        ll.addLast(4);
        ll.add(2, 5);
//        ll.removeFirst();
//        ll.print();
//        ll.removeLast();
//        ll.print();

        System.out.println("size : " + ll.size);
//        System.out.println("key : " + ll.iterativeSearch(3));
//        System.out.println("key : " + ll.iterativeSearch(10));
        System.out.println("key : " + ll.recSearch(3));
        System.out.println("key : " + ll.recSearch(10));

//
    }
}
