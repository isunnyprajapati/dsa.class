package linkedlist;
import static linkedlist.MyLinkedList.*;
import static linkedlist.DoublyLinkedList.*;

public class InsertionInDLL {

    static Node insertionOfHeadInDLL(Node head, int val){
        Node newNode = new Node(val,head,null);
        head.prev = newNode;
        return newNode;
    }

    static Node insertionOfTailInDLL(Node head, int val){
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = new Node(val,null,temp);
        return head;
    }

    static Node insertionBeforeTail(Node head, int val){
        if(head.next == null) return insertionOfHeadInDLL(head,val);
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        Node prev = temp.prev;
        Node newNode = new Node(val,temp,prev);
        prev.next = newNode; temp.prev = newNode;
        return head;
    }

    static Node insertionBeforeKthElement(Node head, int kth, int val){
        Node temp = head; int count = 0;
        while(temp != null){
            count++;
            if(count == kth) break;
            temp = temp.next;
        }
        if(temp.prev == null) return insertionOfHeadInDLL(head,val);
        Node prev = temp.prev;
        Node newNode = new Node(val,temp,prev);
        prev.next = newNode; temp.prev = newNode;
        return head;
    }

    static void insertionBeforeNode(Node temp, int val){
        Node prev = temp.prev;
        Node newNode = new Node(val,temp,prev);
        prev.next = newNode; temp.prev = newNode;
    }

    public static void main(String[] args) {
        int[] arr = {2,3,4,5};
        Node head = arrayToDLL(arr);
//        head = insertionOfHeadInDLL(head,1);
//        head = insertionOfTailInDLL(head,6);
//        head = insertionBeforeTail(head,5);
//        head = insertionBeforeKthElement(head,4,9);
//        insertionBeforeNode(head.next.next,7);
        

        printLinkedList(head);
        System.out.println();
        printLLReverse(head);
    }
}
