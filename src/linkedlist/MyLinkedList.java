package linkedlist;

public class MyLinkedList {

    // length of linked list
    static int lengthOfLinkedList(Node head){
        int count = 0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            count++;
        }
        return count;
    }

    // traversing the linked list
    static Node arrayToLinkedList(int[] arr){
        if(arr.length == 0) return null;
        Node head = new Node(arr[0]);
        Node pointer = head;
        for(int i = 1; i < arr.length; i++){
            Node temp = new Node(arr[i]);
            pointer.next = temp;
            pointer = temp;
        }
        return head;
    }

    // printing ll
    static void printLinkedList(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        int[] arr = {2, 5, 8, 7};
        // creating a new Node from the value of array
        Node x = new Node(arr[0]);
        // printing the data stored in the Node
        System.out.println(x.data);
        // array to linked list and printing it
        Node head = arrayToLinkedList(arr);
//        Node temp = head;
//        while(temp != null){
//            System.out.print(temp.data + " ");
//            temp = temp.next;
//        }
        printLinkedList(head);
        System.out.println();
        int length = lengthOfLinkedList(head);
        System.out.println(length);
    }
}
