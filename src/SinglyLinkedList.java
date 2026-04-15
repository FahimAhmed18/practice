class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}


public class SinglyLinkedList {
    public static void main(String [] args){
        Node head =new Node(187867860);
        head.next =new Node(2090979790);
        head.next.next =new Node(36464640);
        InsertAtFirst(head,40)
    }
    public static void InsertAtFirst(Node head,int val){
        Node newNode = new Node(val);
        newNode.next = head;
        head = newNode;
        printLinkedList(head);
    }
    public static void printLinkedList(Node head){
        Node current = head;
        while(current!=null){
            System.out.println(current.data);
            current=current.next;
        }
    }
}
