package stackqueue;

import linkedlist.Node;

class llStack {
    static Node head = new Node();
    static Node temp = head;
    static int size = 0;
    void push(int element){
        Node ref = new Node(element);
        ref.next = temp;
        temp = ref;
        size += 1;
    }
    void pop(){
        if(temp.next != null){
            Node prev = temp;
            temp = temp.next;
            prev.next = null;
        }
        size -= 1;
    }
    void peek(){
        if(temp.next == null) System.out.println("Empty stack!");
        else System.out.println(temp.data);
    }
    int top(){
        if(temp.next != null) return temp.data;
        else return Integer.MIN_VALUE;
    }
    boolean isEmpty(){
        return size == 0;
    }
    int size(){
//        System.out.println(size);
        return size;
    }
}

public class stackUsingLL {
    public static void main(String[] args) {
        llStack st = new llStack();
        st.push(12);
        st.push(24);
        st.push(36);
        st.size();
        st.pop();
        st.pop();
        st.pop();
        st.peek();
        st.size();
        System.out.println(st.top());
        st.isEmpty();
    }
}
