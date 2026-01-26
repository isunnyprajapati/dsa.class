package linkedlist;

import static linkedlist.MyLinkedList.*;

public class InsertionInLL {

    static Node insertionAtHead(Node head, int val){
        return new Node(val,head);
    }

    static Node insertionAtTail(Node head, int val){
        if(head == null) return new Node(val);
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = new Node(val);
        return head;
    }

    static Node insertionAtKth(Node head, int val, int kth){
        if(head == null) return new Node(val);
        if(kth == 1) return new Node(val,head);
        Node temp = head;
        int count = 0;
        while(temp != null){
            count++;
            if(count == kth-1){
                Node n = new Node(val,temp.next);
                temp.next = n;
                break;
            }
            temp = temp.next;
        }
        return head;
    }

    static Node insertionBeforeValue(Node head, int val, int exVal){
        if(head == null) return null;
        if(exVal == head.data) return new Node(val,head);
        Node temp = head, prev = null;
        while(temp != null){
            if(temp.data == exVal){
                Node n = new Node(val,temp);
                prev.next = n;
            }
            prev = temp;
            temp = temp.next;
        }
        return head;
    }

    public static void main(String[] args) {
        int[] arr = {2,3,5,6};
        Node head = arrayToLinkedList(arr);
//        head = insertionAtHead(head,1);
//        head = insertionAtTail(head,7);
//        head = insertionAtKth(head,4,3);
        head = insertionBeforeValue(head,5,6);
        printLinkedList(head);
    }
}
