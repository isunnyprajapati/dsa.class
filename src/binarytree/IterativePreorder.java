package binarytree;

import java.util.*;

public class IterativePreorder {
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
        List<Integer> list = iterativePreorder(root);
        System.out.println(list);
    }

    // iterative preorder
    static List<Integer> iterativePreorder(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        if (root == null) return list;
        Stack<TreeNode> st = new Stack<>();
        st.push(root);
        while (!st.isEmpty()) {
            list.add(st.peek().data);
            TreeNode right = st.peek().right;
            TreeNode left = st.peek().left;
            st.pop();
            if (right != null) st.push(right);
            if (left != null) st.push(left);
        }
        return list;
    }
}
