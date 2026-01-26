package stackqueue;

class QueueStack {
    static llQueue q = new llQueue();
    void push(int element){
        int size = q.size();
        q.push(element);
        for(int i = 0; i < size; i++){
            q.push(q.top());
            q.pop();
        }
    }
    void pop(){
        q.pop();
    }
    int top(){
        return q.top();
    }
    void peek(){
        q.peek();
    }
    boolean isEmpty(){
        return q.isEmpty();
    }
    int size(){
        return q.size();
    }
}

public class StackUsingQueue {
    public static void main(String[] args) {
        QueueStack st = new QueueStack();
        st.push(23);
        st.push(87);
        st.push(90);
        st.peek();
        st.pop();
        st.peek();
    }
}
