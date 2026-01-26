package stackqueue;

import java.util.Stack;

class StackQueue {
    // here push operation takes a lot of time...
    // so for less push operation this implementation is good;
    // for optimised push operation --> stackQueue2
    static Stack<Integer> st1 = new Stack<>();
    static Stack<Integer> st2 = new Stack<>();
    void push(int element){
        while(!st1.isEmpty()){
            st2.push(st1.peek());
            st1.pop();
        }
        st1.push(element);
        while(!st2.isEmpty()){
            st1.push(st2.peek());
            st2.pop();
        }
    }
    void pop(){
        st1.pop();
    }
    void peek(){
        System.out.println(st1.peek());
    }
    int top(){
        return st1.peek();
    }
    int size() {
        return st1.size();
    }
}

class StackQueue2 {
    // here push is optimised but pop() and top() are not...
    // so for large push operation this implementation is good;
    static Stack<Integer> st1 = new Stack<>();
    static Stack<Integer> st2 = new Stack<>();
    void push(int element){
        st1.push(element);
    }
    void pop(){
        if(!st2.isEmpty()) st2.pop();
        else {
            while(!st1.isEmpty()) {
                st2.push(st1.peek());
                st1.pop();
            }
            st2.pop();
        }
    }
    void peek(){
        System.out.println(top());
    }
    int top(){
        if(st2.isEmpty()) {
            while(!st1.isEmpty()){
                st2.push(st1.peek());
                st1.pop();
            }
        }
        return st2.peek();
    }
    int size() {
        return st1.size();
    }
}

public class QueueUsingStack {
    public static void main(String[] args) {
     StackQueue2 q = new StackQueue2();
     q.push(23);
     q.push(45);
     q.push(67);
     q.push(89);
     q.peek();
     q.pop();
     q.peek();
    }
}
