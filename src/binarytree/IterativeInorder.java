package binarytree;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class IterativeInorder {
    public static void main(String[] args) {
        // tree creation
        TreeNode root = new TreeNode(1, new TreeNode(), new TreeNode());
        TreeNode left1 = root.left;
        left1.data = 2;
        left1.left = new TreeNode(4);
        left1.right = new TreeNode(5);
        TreeNode right1 = root.right;
        right1.data = 3;
        right1.left = new TreeNode(6);
        right1.right = new TreeNode(7);
        // iterativePreorder call
        List<Integer> list = iterativeInorder(root);
        System.out.println(list);
    }

    // inorder iterative method
    static List<Integer> iterativeInorder(TreeNode root) {
        List<Integer> finalList = new ArrayList<>();
        if (root == null) return finalList;
        Stack<TreeNode> st = new Stack<>();
        TreeNode temp = root;
        while (true) {
            if (temp != null) {
                st.push(temp);
                temp = temp.left;
            }
            else {
                if (st.isEmpty()) break;
                finalList.add(st.peek().data);
                temp = st.peek().right;
                st.pop();
            }
        }
        return finalList;
    }
}
