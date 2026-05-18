package stackqueue;

class myStack {
    static int size;

    myStack() {
        size = 100;
    }

    myStack(int size) {
        myStack.size = size;
    }

    static int n = 100;
    static int[] arr = new int[n];
    static int ptr = -1;

    void push(int element) {
        if (ptr + 1 < n) {
            arr[++ptr] = element;
        } else
            System.out.println("Stack is full! Can't store " + element);
    }

    void pop() {
        if (ptr >= 0)
            ptr--;
    }

    int top() {
        if (ptr == -1)
            return Integer.MIN_VALUE;
        return arr[ptr];
    }

    void peek() {
        if (ptr == -1)
            System.out.println("Empty stack! Can't peek");
        else
            System.out.println(arr[ptr]);
    }

    boolean isEmpty() {
        if (ptr == -1) {
            System.out.println("true");
            return true;
        } else {
            System.out.println("false");
            return false;
        }
    }

    int size() {
        System.out.println(ptr + 1);
        return ptr + 1;
    }
}

public class ImplementationOfStack { // using array
    public static void main(String[] args) {
        myStack st = new myStack();
        st.push(12);
        st.push(34);
        st.push(45);
        st.push(23);
        st.push(34);
        st.pop();
        System.out.println(st.top());
        st.peek();
        st.pop();
        st.pop();
        st.pop();
        st.pop();
        st.pop();
        System.out.println(st.top());
        st.peek();
        st.isEmpty();
    }
}
