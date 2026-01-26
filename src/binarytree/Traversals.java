package binarytree;

import java.util.ArrayList;
import java.util.List;

public class Traversals {
    public static void main(String[] args) {
        // tree creation
        TreeNode root = new TreeNode(1,new TreeNode(),new TreeNode());
        TreeNode left1 = root.left;
        left1.data = 2;
        left1.left = new TreeNode(4);
        left1.right = new TreeNode(5);
        TreeNode right1 = root.right;
        right1.data = 3;
        right1.left = new TreeNode(6);
        right1.right = new TreeNode(7);
        // Traversal calls
        List<Integer> list = inorderTraversal(root);
        System.out.println(list);
    }

    // preorderTraversal
    public static List<Integer> preorderTraversal(TreeNode root) {
        if (root == null) return new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        list.add(root.data);
        list.addAll(preorderTraversal(root.left));
        list.addAll(preorderTraversal(root.right));
        return list;
    }

    // postorder Traversal
    public static List<Integer> inorderTraversal(TreeNode root) {
        if (root == null) return new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        list.addAll(inorderTraversal(root.left));
        list.add(root.data);
        list.addAll(inorderTraversal(root.right));
        return list;
    }

    // postorderTraversal
    public static List<Integer> postorderTraversal(TreeNode root) {
        if (root == null) return new ArrayList<>();
        List<Integer> list =  new ArrayList<>();
        list.addAll(postorderTraversal(root.left));
        list.addAll(postorderTraversal(root.right));
        list.add(root.data);
        return list;
    }
}
