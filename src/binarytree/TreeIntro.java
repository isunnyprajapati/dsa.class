package binarytree;

import java.util.ArrayList;
import java.util.List;

public class TreeIntro {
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

        binsert(root, 5);

        // Traversal calls
        List<Integer> list = preorderTraversal(root);
        System.out.println(list);
    }


    // insertion of a node
    static void binsert(TreeNode root, int data) {
        insert(root, data);
    }
    static TreeNode insert(TreeNode root, int data) {
        if (root == null) return new TreeNode(data);
        else {
            if (root.data <= data) root.left = insert(root.left, data);
            else root.right = insert(root.right, data);
        }
        return root;
    }

    // preorderTraversal
    static List<Integer> preorderTraversal(TreeNode root) {
        if (root == null) return new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        list.add(root.data);
        list.addAll(preorderTraversal(root.left));
        list.addAll(preorderTraversal(root.right));
        return list;
    }

    // inorder Traversal
    static List<Integer> inorderTraversal(TreeNode root) {
        if (root == null) return new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        list.addAll(inorderTraversal(root.left));
        list.add(root.data);
        list.addAll(inorderTraversal(root.right));
        return list;
    }

    // postorderTraversal
    static List<Integer> postorderTraversal(TreeNode root) {
        if (root == null) return new ArrayList<>();
        List<Integer> list =  new ArrayList<>();
        list.addAll(postorderTraversal(root.left));
        list.addAll(postorderTraversal(root.right));
        list.add(root.data);
        return list;
    }
}
