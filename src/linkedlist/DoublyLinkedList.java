package linkedlist;

import static linkedlist.MyLinkedList.*;

public class DoublyLinkedList {

    static Node arrayToDLL(int[] arr){
        if(arr.length == 0) return null;
        Node head = new Node(arr[0]);
        Node temp = head;
        for(int i = 1; i < arr.length; i++){
            Node newnode = new Node(arr[i],null,temp);
            temp.next = newnode;
            temp = temp.next;
        }
        return head;
    }
    static Node tailOfDLL(Node head){
        if(head == null) return null;
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        return temp;
    }
    static void printLLReverse(Node head){
        Node temp = tailOfDLL(head);
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
    }

    public static void main(String[] args) {
        int[] arr = {2,3,4,5};
        Node head = arrayToDLL(arr);
        printLinkedList(head);
    }
}
