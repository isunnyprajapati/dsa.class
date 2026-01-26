package stackqueue;

import linkedlist.Node;

class llQueue {
    Node head = new Node();
    Node first = head, last = head;
    int size = 0;
    void push(int element){
        Node temp = new Node(element);
        last.next = temp;
        last = temp;
        size += 1;
        if(size == 1) first = last;
    }
    void pop(){
        if(size == 0) return;
        if(size ==  1) {
            first = last = head;
            size -= 1;
        }
        else {
            Node temp = first;
            first = first.next;
            temp.next = null;
            size -= 1;
        }
    }
    int top(){
        if(size == 0) return Integer.MIN_VALUE;
        else return first.data;
    }
    void peek(){
        if(size == 0) System.out.println("Queue is empty!");
        else System.out.println(first.data);
    }
    Boolean isEmpty(){
        return size == 0;
    }
    int size(){
        return size;
    }
}

public class queueUsingLL {
    public static void main(String[] args) {
        llQueue q = new llQueue();
        q.push(34);
        q.push(56);
        q.push(78);
        q.peek();
        q.pop();
        q.peek();
        q.pop();
        q.pop();
        q.pop();
        q.peek();
        q.push(9);
        q.peek();
        q.pop();
        q.peek();
    }
}
