package linkedlist;
import static linkedlist.MyLinkedList.*;
import static linkedlist.DoublyLinkedList.*;

public class DeletionInDLL {

    static Node deletionOfHeadInDLL(Node head){
        if(head == null || head.next == null) return null;
        Node temp = head;
        head = head.next;
        head.prev = null;
        temp.next = null;
        return head;
    }

    static Node deletionOfTailInDLL(Node head){
        if(head == null || head.next == null) return null;
        Node temp = head;
        while(temp.next.next != null){
            temp = temp.next;
        }
        temp.next.prev = null;
        temp.next = null;
        return head;
    }

    static Node deletionOfKthInDLL(Node head, int kth){
        Node temp = head; int count = 0;
        while(temp != null){
            count++;
            if(count == kth) break;
            temp = temp.next;
        }
        if(temp == null) return head;
        if(temp.next == null && temp.prev == null) return null; // for one element in DLL
        if(temp.prev == null) return deletionOfHeadInDLL(head); // for head (kth == 1)
        if(temp.next == null) return deletionOfTailInDLL(head); // if kth were to be last element
        // for any element in between
        Node prev = temp.prev, next = temp.next;
        temp.prev = null; temp.next = null;
        prev.next = next; next.prev = prev;
        return head;
    }

    static void deletionOfNode(Node temp){
        if(temp.next == null) {
            temp.prev.next = null;
            temp.prev = null;
            return;
        }
        Node prev = temp.prev; Node next = temp.next;
        prev.next = next; next.prev = prev;
        temp.next = null; temp.prev = null;
    }

    public static void main(String[] args) {
        int[] arr = {2,3};
        Node head = arrayToDLL(arr);
//        head = deletionOfHeadInDLL(head);
//        head = deletionOfTailInDLL(head);
        head = deletionOfKthInDLL(head,2);
//        deletionOfNode(head.next);

        printLinkedList(head);
    }
}
