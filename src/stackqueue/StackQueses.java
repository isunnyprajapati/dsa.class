package stackqueue;

import java.util.ArrayList;
import java.util.Stack;

class MinStackBrute {
    Stack<int[]> st = new Stack<>();
    int[] valPair = new int[2];
    void push(int element){
        if(st.isEmpty()){
            valPair[0] = element;
            valPair[1] = element;
            st.push(valPair);
            valPair = new int[2];
        }
        else {
            if(element <= st.peek()[1]){
                valPair[0] = element;
                valPair[1] = element;
                st.push(valPair);
                valPair = new int[2];
            }
            else {
                valPair[0] = element;
                valPair[1] = st.peek()[1];
                st.push(valPair);
                valPair = new int[2];
            }
        }
    }
    void pop(){
        st.pop();
    }
    int top(){
        return st.peek()[0];
    }
    int getMin(){
        return st.peek()[1];
    }
}
class MinStack {
    // this stack implementation allows to get minimum of stack values through getMin() method;
    Stack<Integer> st = new Stack<>();
    int min = Integer.MAX_VALUE;
    void push(int element){
        if(st.isEmpty()){
            st.push(element);
            min = element;
        }
        else if(element >= min){
            st.push(element);
        }
        else {
            st.push(2 * element - min);
            min = element;
        }
    }
    void pop(){
        if(st.peek() >= min) st.pop();
        else {
            min = 2 * min - st.peek();
            st.pop();
        }
    }
    int peek(){
        if(st.peek() >= min) return st.peek();
        else return min;
    }
    int getMin(){
        return min;
    }
}

public class StackQueses {

    static boolean checkForBalancedParenthesis(String str){
        if(str.isEmpty() || str.length() == 1) return false;
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == '(' || str.charAt(i) == '[' || str.charAt(i) == '{'){
                st.push(str.charAt(i));
            }
            else {
                if(st.isEmpty()) return false;
                else {
                    char ch = st.peek(); st.pop();
                    if((ch == '(' && str.charAt(i) == ')') || (ch == '[' && str.charAt(i) == ']')
                            || (ch == '{' && str.charAt(i) == '}')) ;
                    else return false;
                }
            }
        }
        return st.isEmpty();
    }

    static int priority(char ch){
        if(ch == '^') return 3;
        else if(ch == '*' || ch == '/') return 2;
        else if(ch == '+' || ch == '-') return 1;
        else return -1;
    }
    static String infixToPostfix(String str){
        Stack<Character> st = new Stack<>(), ans = new Stack<>();
        for(int i = 0; i < str.length(); i++){
            if((str.charAt(i) >= 'A' && str.charAt(i) <= 'Z') || (str.charAt(i) >= 'a' && str.charAt(i) <= 'z')
                                                              || (str.charAt(i) >= '0' && str.charAt(i) <= '9')){
                ans.push(str.charAt(i));
            }
            else if(str.charAt(i) == '(') st.push(str.charAt(i));
            else if(str.charAt(i) == ')') {
                while(st.peek() != '('){
                    ans.push(st.peek());
                    st.pop();
                }
                st.pop();
            }
            else {
                while(!st.isEmpty() && (priority(str.charAt(i)) <= priority(st.peek()))){
                    ans.push(st.peek());
                    st.pop();
                }
                st.push(str.charAt(i));
            }
        }
        if(!st.isEmpty()) {
            while(!st.isEmpty()) {
                ans.push(st.peek());
                st.pop();
            }
        }
        String ansStr = "";
        while(!ans.isEmpty()){
            char temp = ans.peek(); ans.pop();
            String tmp = String.valueOf(temp);
            ansStr = ansStr.concat(tmp);
        }
        StringBuilder sbr = new StringBuilder(ansStr);
        sbr.reverse();
        return sbr.toString();
    }

    static String infixToPrefix(String str){
        StringBuilder sbr = new StringBuilder(str);
        sbr.reverse();
        for(int i = 0; i < sbr.length(); i++){
            if(sbr.charAt(i) == ')') sbr.setCharAt(i,'(');
            else if(sbr.charAt(i) == '(') sbr.setCharAt(i,')');
        }
        str = sbr.toString();
        Stack<Character> st = new Stack<>();
        String ans = "";
        for (int i = 0; i < str.length(); i++){
            if((str.charAt(i) >= 'A' && str.charAt(i) <= 'Z') || (str.charAt(i) >= 'a' && str.charAt(i) <= 'z')
                    || (str.charAt(i) >= '0' && str.charAt(i) <= '9')){
                ans += (str.charAt(i));
            }
            else if(str.charAt(i) == '(') st.push(str.charAt(i));
            else if(str.charAt(i) == ')') {
                while(st.peek() != '('){
                    ans += (st.peek());
                    st.pop();
                }
                st.pop();
            }
            else {
                if(str.charAt(i) == '^'){
                    while(!st.isEmpty() && (str.charAt(i) <= st.peek())){
                        ans += st.peek();
                        st.pop();
                    }
                }
                else {
                    while(!st.isEmpty() && (str.charAt(i) < st.peek())){
                        ans += st.peek();
                        st.pop();
                    }
                }
                st.push(str.charAt(i));
            }
        }
        while(!st.isEmpty()){
            ans += st.peek();
            st.pop();
        }
        StringBuilder sbr2 = new StringBuilder(ans);
        sbr2.reverse();
        return sbr2.toString();
    }

    static String postfixToInfix(String str){
        Stack<String> ans = new Stack<>();
        String tempString = "";
        for(int i = 0; i < str.length(); i++){
            if((str.charAt(i) >= 'A' && str.charAt(i) <= 'Z') || (str.charAt(i) >= 'a' && str.charAt(i) <= 'z')
                    || (str.charAt(i) >= '0' && str.charAt(i) <= '9')){
                tempString += str.charAt(i);
                ans.push(tempString);
                tempString = "";
            }
            else {
                String str1 = ans.peek(); ans.pop();
                String str2 = ans.peek(); ans.pop();
                tempString += str.charAt(i);
                ans.push("(" + (str2 + tempString + str1) + ")");
                tempString = "";
            }
        }
        return ans.peek();
    }

    static String prefixToInfix(String str){
        Stack<String> ans = new Stack<>();
        String tempString = "";
        for(int i = str.length()-1; i >= 0; i--){
            if((str.charAt(i) >= 'A' && str.charAt(i) <= 'Z') || (str.charAt(i) >= 'a' && str.charAt(i) <= 'z')
                    || (str.charAt(i) >= '0' && str.charAt(i) <= '9')){
                tempString += str.charAt(i);
                ans.push(tempString);
                tempString = "";
            }
            else {
                String str1 = ans.peek(); ans.pop();
                String str2 = ans.peek(); ans.pop();
                tempString += str.charAt(i);
                ans.push("(" + (str1 + tempString + str2) + ")");
                tempString = "";
            }
        }
        return ans.peek();
    }

    static String postfixToPrefix(String str){
        Stack<String> ans = new Stack<>();
        String tempString = "";
        for(int i = 0; i < str.length(); i++){
            if((str.charAt(i) >= 'A' && str.charAt(i) <= 'Z') || (str.charAt(i) >= 'a' && str.charAt(i) <= 'z')
                    || (str.charAt(i) >= '0' && str.charAt(i) <= '9')){
                tempString += str.charAt(i);
                ans.push(tempString);
                tempString = "";
            }
            else {
                String str1 = ans.peek(); ans.pop();
                String str2 = ans.peek(); ans.pop();
                tempString += str.charAt(i);
                ans.push((tempString + str2 + str1));
                tempString = "";
            }
        }
        return ans.peek();
    }

    static String prefixToPostfix(String str){
        Stack<String> ans = new Stack<>();
        String tempString = "";
        for(int i = str.length()-1; i >= 0; i--){
            if((str.charAt(i) >= 'A' && str.charAt(i) <= 'Z') || (str.charAt(i) >= 'a' && str.charAt(i) <= 'z')
                    || (str.charAt(i) >= '0' && str.charAt(i) <= '9')){
                tempString += str.charAt(i);
                ans.push(tempString);
                tempString = "";
            }
            else {
                String str1 = ans.peek(); ans.pop();
                String str2 = ans.peek(); ans.pop();
                tempString += str.charAt(i);
                ans.push((str1 + str2 + tempString));
                tempString = "";
            }
        }
        return ans.peek();
    }

    static int[] nextGreaterElement(int[] arr){
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[arr.length];
        for(int i = arr.length-1; i >= 0; i--){
            if(st.isEmpty()) {
                st.push(arr[i]);
                ans[i] = -1;
            }
            else {
                while(!st.isEmpty()){
                    if(arr[i] >= st.peek()) st.pop();
                    else {
                        ans[i] = st.peek();
                        st.push(arr[i]);
                        break;
                    }
                }
                if(st.isEmpty()) {
                    ans[i] = -1;
                    st.push(arr[i]);
                }
            }
        }
        return ans;
    }

    static int[] nextGreaterElement2(int[] arr){
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[arr.length];
        for(int i = arr.length-1; i >= 0; i--){
            if(st.isEmpty()) st.push(arr[i]);
            else {
                while(!st.isEmpty() && arr[i] >= st.peek()) st.pop();
                st.push(arr[i]);
            }
        }
        for(int i = arr.length-1, j = 0; i >= 0; i--, j++){
            if(st.isEmpty()) {
                st.push(arr[i]);
                ans[i] = -1;
            }
            else {
                while(!st.isEmpty()){
                    if(arr[i] >= st.peek()) st.pop();
                    else {
                        ans[i] = st.peek();
                        st.push(arr[i]);
                        break;
                    }
                }
                if(st.isEmpty()) {
                    ans[i] = -1;
                    st.push(arr[i]);
                }
            }
        }
        return ans;
    }

    static int[] previousSmallerElement(int[] arr){
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[arr.length];
        for(int i = 0; i < arr.length; i++){
            if(st.isEmpty()) {
                st.push(arr[i]);
                ans[i] = -1;
            }
            else {
                while(!st.isEmpty()){
                    if(arr[i] <= st.peek()) st.pop();
                    else {
                        ans[i] = st.peek();
                        st.push(arr[i]);
                        break;
                    }
                }
                if(st.isEmpty()) {
                    ans[i] = -1;
                    st.push(arr[i]);
                }
            }
        }
        return ans;
    }

    static int[] leftMax(int[] arr){
        int[] ans = new int[arr.length];
        ans[0] = arr[0];
        for(int i = 1; i < arr.length; i++){
            ans[i] = Math.max(arr[i - 1], arr[i]);
        }
        return ans;
    }
    static int[] rightMax(int[] arr){
        int[] ans = new int[arr.length];
        ans[ans.length-1] = arr[arr.length-1];
        for(int i = arr.length-2; i >= 0; i--){
            ans[i] = Math.max(arr[i + 1], arr[i]);
        }
        return ans;
    }
    static int trappingRainWaterBrute(int[] arr){
        int quantity = 0;
        for(int i = 0; i < arr.length; i++){
            int[] leftMax = leftMax(arr);
            int[] rightMax = rightMax(arr);
            if(leftMax[i] > arr[i] && rightMax[i] > arr[i])
                quantity += Math.min(leftMax[i],rightMax[i]) - arr[i];
        }
        return quantity;
    }
    static int trappingRainWater(int[] arr){
        int leftMax = arr[0], rightMax = arr[arr.length-1];
        int i = 0, j = arr.length-1, totalQty = 0;
        while(i < j){
            if(arr[i] <= arr[j]) {
                if(arr[i] < leftMax)
                    totalQty += Math.min(leftMax,rightMax) - arr[i];
                i++;
            }
            else {
                if(arr[j] < rightMax)
                    totalQty += Math.min(leftMax,rightMax) - arr[j];
                j--;
            }
            leftMax = Math.max(leftMax,arr[i]);
            rightMax = Math.max(rightMax,arr[j]);
        }
        return totalQty;
    }

    static int sumOfSubArrayMinimumsBrute(int[] arr){
        int minSum = 0;
        for(int i = 0; i < arr.length; i++){
            int min = arr[i];
            for(int j = i; j < arr.length; j++) {
                min = Math.min(arr[j],min);
                minSum += min;
            }
        }
        return minSum;
    }
    static int[] findPSE(int[] arr){
        int[] pse = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < arr.length; i++) {
            while(!st.isEmpty() && arr[i] < arr[st.peek()])
                st.pop();
            pse[i] = st.isEmpty()? -1 : st.peek();
            st.push(i);
        }
        return pse;
    }
    static int[] findNSE(int[] arr){
        int[] nse = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for (int i = arr.length-1; i >= 0; i--) {
            while(!st.isEmpty() && arr[i] <= arr[st.peek()])
                st.pop();
            nse[i] = st.isEmpty()? arr.length : st.peek();
            st.push(i);
        }
        return nse;
    }
    static int sumOfSubArrayMinimums(int[] arr){
        int[] pse = findPSE(arr), nse = findNSE(arr);
        int minSum = 0; // tc = total contribution
        for(int i = 0; i < arr.length; i++){
            int tc = ((i - pse[i]) * (nse[i] - i)) * arr[i];
            minSum += tc;
        }
        return minSum;
    }

    static int[] findPLE(int[] arr){
        int[] ple = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < arr.length; i++) {
            while(!st.isEmpty() && arr[i] > arr[st.peek()])
                st.pop();
            ple[i] = st.isEmpty()? -1 : st.peek();
            st.push(i);
        }
        return ple;
    }
    static int[] findNLE(int[] arr){
        int[] nle = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for (int i = arr.length-1; i >= 0; i--) {
            while(!st.isEmpty() && arr[i] >= arr[st.peek()])
                st.pop();
            nle[i] = st.isEmpty()? arr.length : st.peek();
            st.push(i);
        }
        return nle;
    }
    static int sumOfSubArrayRanges(int[] arr){
        int[] pse = findPSE(arr), ple = findPLE(arr),
                nse = findNSE(arr), nle = findNLE(arr);
        int minSum = 0, maxSum = 0; // tc = total contribution
        for(int i = 0; i < arr.length; i++){
            int tc1 = ((i - pse[i]) * (nse[i] - i)) * arr[i];
            minSum += tc1;
            int tc2 = ((i - ple[i]) * (nle[i] - i)) * arr[i];
            maxSum += tc2;
        }
        return maxSum - minSum;
    }

    static ArrayList<Integer> asteroidCollision(int[] arr){
        ArrayList<Integer> li = new ArrayList<>();
        for(int i = 0; i < arr.length; i++){
            if(li.isEmpty()) li.add(arr[i]);
            else if(li.get(li.size()-1) < 0) li.add(arr[i]);
            else {
                if(arr[i] < 0){
                    while(!li.isEmpty() && (-1*arr[i]) > li.get(li.size()-1)){
                        if(li.get(li.size()-1) < 0) break;
                        li.remove(li.size()-1);
                    }
                    if((-1*arr[i]) == li.get(li.size()-1)) li.remove(li.size()-1);
                    else if(li.isEmpty() || li.get(li.size()-1) < 0) li.add(arr[i]);
                }
                else li.add(arr[i]);
            }
        }
        return li;
    }

    static int largestRectangleInHistogram(int[] arr){
        Stack<Integer> st = new Stack<>();
        int maxArea = 0;
        for(int i = 0; i < arr.length; i++){
            if(st.isEmpty()) st.push(i);
            else{
                if(arr[i] < arr[st.peek()]){
                    while (!st.isEmpty() && arr[i] < arr[st.peek()]) {
                        int element = st.peek();
                        st.pop();
                        int prevSmall = st.isEmpty()? -1 : st.peek();
                        maxArea = Math.max(maxArea,arr[element] * (i - prevSmall - 1));
                    }
                    st.push(i);
                }
                else st.push(i);
            }
        }
        while (!st.isEmpty()) {
            int element = st.peek();
            st.pop();
            int prevSmall = st.isEmpty()? -1 : st.peek();
            maxArea = Math.max(maxArea,arr[element] * (arr.length - prevSmall - 1));
        }
        return maxArea;
    }

    static int[][] prefixSum(int[][] arr){
        int sum = 0;
        int[][] ps = new int[arr.length][arr[0].length];
        for(int i = 0; i < arr[0].length; i++){
            for(int j = 0; j < arr.length; j++){
                sum = (arr[j][i] == 0) ? 0 : sum + arr[j][i];
                ps[j][i] = sum;
            }
            sum = 0;
        }
        return ps;
    }
    static int maximalRectangle(int[][] arr){
        int[][] prefixSum = prefixSum(arr);
        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            sum = Math.max(sum, largestRectangleInHistogram(prefixSum[i]));
        }
        return sum;
    }

    static int trial(int k){
        System.out.println(k);
        return k*k;
    }

    public static void main(String[] args) {
        String infix = "a+b*(c^d-e)";
        String infix2 = "F+D-C*(B+A)";
        String postfix = "AB-DE+F*/";
        String prefix = "*+PQ-MN";
        int[] arr = {4,12,5,3,1,2,5,3,1,2,4,6};
        int[][] arr2d = {{1,0,1,0,1},{1,0,1,1,1},{1,1,1,1,1},{1,0,0,1,0}};


        System.out.println(maximalRectangle(arr2d));
//        int[][] ans = prefixSum(arr2d);
//        for (int[] i : ans) {
//            for (int j : i) {
//                System.out.print(j + " ");
//            }
//            System.out.println();
//        }
//        int ans = sumOfSubArrayRanges(new int[]{1,2,3});
//        System.out.println(ans);
//        int[] ans1 = asteroidCollision(new int[]{4,7,1,1,2,-3,-7,17,15,-16});
//        int[] ans2 = findNLE(new int[]{1,4,6,7,3,7,8,1});
//        for(int i : ans1) System.out.print(i + " ");
//        System.out.println();
//        for(int i : ans2) System.out.print(i + " ");
//        String test = prefixToPostfix(prefix);
//        System.out.println(test);
    }
}
