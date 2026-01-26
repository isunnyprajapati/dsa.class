package stackqueue;

class MyQueue {
    static int[] arr = new int[100];
    static int first = -1, last = -1;
    static int currSize = 0, size = arr.length;
    void push(int element){
        if(currSize == size) {
            System.out.println("Queue is full! Can't store " + element);
            return;
        }
        last++;
        if(currSize < size && last >= size) last = 0;
        arr[last] = element;
        currSize += 1;
        if(currSize < size && first == size) first = 0;
        else if(currSize == 1) first = last;
    }
    void pop(){
        if(first >= size && currSize > 0) {
            first = 0; currSize--;
        }
        else if(currSize > 0) {
            first++; currSize--;
        }
    }
    int top(){
        if(currSize > 0) return arr[first];
        else return Integer.MIN_VALUE;
    }
    void peek(){
        if(currSize <= 0) System.out.println("Can't peek! Queue is null");
        else System.out.println(arr[first]);
    }
    boolean isEmpty(){
        if(currSize == 0) {
            System.out.println("true");
            return true;
        }
        else {
            System.out.println("false");
            return false;
        }
    }
    int size(){
        return currSize;
    }
}
class MyQueueOpt {
    static int size = 5, currSize = 0;
    static int start = -1, end = -1;
    static int[] arr = new int[size];
    void push(int element){
        if(currSize == size) {
            System.out.println("Queue is full! Can't store " + element);
            return;
        }
        if(currSize == 0) {
            start = 0; end = 0;
        }
        else end = (end + 1) % size;
        arr[end] = element; currSize++;
    }
    void pop(){
        if(currSize == 0) return;
        if(currSize == 1) start = end = -1;
        else start = (start + 1) % size;
        currSize--;
    }
    int top(){
        if(currSize == 0) return Integer.MIN_VALUE;
        return arr[start];
    }
    int size(){
        return currSize;
    }
    boolean isEmpty(){
        return currSize <= 0;
    }
}

public class ImplementationOfQueue {
    public static void main(String[] args) {
        MyQueue q = new MyQueue();
        q.pop();
        q.push(12);
        q.push(56);
        q.push(56);
        q.pop();
        q.pop();
        q.pop();
        q.push(65);
        q.push(90);
        q.push(92);
        q.peek();
        q.pop();
        q.pop();
        q.pop();
        q.pop();
        q.pop();
        q.push(23);
        System.out.println(q.top());
    }
}
