package linkedlist;

public class Node {
    // LL--> Linked List
    // DLL--> Doubly linked list
    public int data; // the data value
    public Node next; // the reference to the next Node in the linked list
    public Node prev; // the reference to the prev Node in the linked list (for DLL)
    // constructors
    public Node(){
        this.data = 0; // Initialize data with 0
        this.next = null; // Initialize next with null
        this.prev = null; // Initialize prev with null (for DLL)
    }
    public Node(int data) {
        this.data = data; // Initialize data with the provided value
        this.next = null; // Initialize next as null since it's the end of the list
        this.prev = null; // Initialize next as null since it may br the start of the list (in DLL)
    }
    public Node(int data, Node next) {
        this.data = data; // Initialize data with the provided value
        this.next = next; // Initialize next with the provided reference
        this.prev = null; // Initialize prev with null
    }
    public Node(int data, Node next, Node prev){
        this.data = data; // Initialize data with the provided value
        this.next = next; // Initialize next with the provided reference
        this.prev = prev; // Initialize prev with the provided reference (for DLL)
    }
}
