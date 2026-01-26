package linkedlist;

import static linkedlist.MyLinkedList.*;

public class DeletionInLL {

    static Node deletionFromHead(Node head, int nodes){
        if(nodes > lengthOfLinkedList(head)) return null;
        if(head == null) return head;
        Node temp = head;
        for(int i = 0; i != nodes; i++){
            temp = temp.next;
        }
        return temp;
    }

    static Node deletionFromTail(Node head, int nodes){
        if(head == null || head.next == null) return null;
        for(int i = 0; i != nodes; i++){
            Node temp = head;
            while(temp.next.next != null){
                temp = temp.next;
            }
            temp.next = null;
        }
        return head;
    }

    static Node deletionOfKthNode(Node head, int kth){
        Node temp = head, prev = null;
        if(head == null) return head;
        if(kth == 1) return head.next;
        int count = 0;
        while(temp != null){
            count++;
            if(count == kth){
                prev.next = temp.next;
                break;
            }
            prev = temp;
            temp = temp.next;
        }
        return head;
    }

    static Node deletionByValue(Node head, int val){
        Node temp = head, prev = null;
        if(head == null) return head;
        if(head.data == val) return head.next;
        int count = 0;
        while(temp != null){
            if(temp.data == val){
                prev.next = temp.next;
                break;
            }
            prev = temp;
            temp = temp.next;
        }
        return head;
    }

    public static void main(String[] args) {
        int[] arr = {2,3,4,5,6};
        Node head = arrayToLinkedList(arr);
        printLinkedList(head);
        System.out.println();
//        head = deletionFromHead(head,3);
//        head = deletionFromTail(head,2);
//        head = deletionOfKthNode(head,0);
//        head = deletionByValue(head,5);
        printLinkedList(head);
    }
}
