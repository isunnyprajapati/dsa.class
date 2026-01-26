package binarytree;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class IterativePostorder {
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
        List<Integer> list = iterativePostorder(root);
        System.out.println(list);
    }

    static List<Integer> iterativePostorder(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        if (root == null) return list;
        Stack<TreeNode> st1 = new Stack<>();
        Stack<TreeNode> st2 = new Stack<>();
        st1.push(root);
        while (!st1.isEmpty()) {
            root = st1.pop();
            st2.push(root);
            if (root.left != null) st1.push(root.left);
            if (root.right != null) st1.push(root.right);
        }
        while (!st2.isEmpty()) {
            list.add(st2.pop().data);
        }
        return list;
    }
}
