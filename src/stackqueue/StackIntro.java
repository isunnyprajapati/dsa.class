package stackqueue;

import java.util.Stack;

public class StackIntro {
    public static void main(String[] args) {
        // * java's inbuild stack
        Stack<Integer> st = new Stack<>();
        st.push(3); st.push(23);
        st.push(4); st.push(45);
        st.pop(); st.pop();
        System.out.println(st.peek());
        System.out.println(st);
    }
}
