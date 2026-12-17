public class LinkedList {
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data =data;
            this.next = null;
        }
    }
    public Node head;
    public Node tail;
    public static void  main(String[] args){
        LinkedList ll = new LinkedList();
//        ll.head = new Node(1);
//        ll.tail = new Node(2);  instead of this we will create the method for adding removing data
//
    }
}
