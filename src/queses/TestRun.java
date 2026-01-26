package queses;

class Node {
    int data;
    Node next;
    Node prev;
    Node(){
        this.data = 0;
        this.next = null;
    }
    Node(int data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }
    Node(int data, Node next){
        this.data = data;
        this.next = next;
        this.prev = null;
    }
    Node(int data, Node next, Node prev){
        this.data = data;
        this.next = next;
        this.prev = prev;
    }
}
public class TestRun {
    static Node arrayToLL(int[] arr){
        Node head = new Node(arr[0]);
        Node pointer = head;
        // array to pointer
        for(int i = 1; i < arr.length; i++){
            Node temp = new Node(arr[i]);
            pointer.next = temp;
            pointer = temp;
        }
        return head;
    }
    static void printLL(Node head){
        Node pnt = head;
        while(pnt != null){
            System.out.print(pnt.data + " ");
            pnt = pnt.next;
        }
    }

    static Node arrayToDLL(int[] arr){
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
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        return temp;
    }
    static void printLLReverse(Node tail){
        Node temp = tail;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
    }
    public static void main(String[] args) {
        int[] arr = {2,3,4,5};
        Node head = arrayToDLL(arr);
        Node tail = tailOfDLL(head);
        printLL(head);
        System.out.println();
        printLLReverse(tail);
    }
}


