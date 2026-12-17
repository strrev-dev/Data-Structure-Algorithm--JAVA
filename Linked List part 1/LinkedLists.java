public class LinkedLists {
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data =data;
            this.next = null;
        }
    }
    public void addFirst(int data){
         Node newNode = new Node(data);
         if(head == null){
             head = tail = newNode;
             return; /// step 1 create new node
         }
        newNode.next = head; // step 2 newnode next's will point to head of exisiting node
        head = newNode;
    }
    public Node head;
    public Node tail;
    public static void  main(String[] args){
        LinkedLists ll = new LinkedLists();
//        ll.head = new Node(1);
//        ll.tail = new Node(2);  instead of this we will create the method for adding removing data
        ll.addFirst(1);
        ll.addFirst(2);
        System.out.println(ll.head.data);
        System.out.println(ll.tail.data);
        System.out.println(ll.tail.next);
//
    }
}
