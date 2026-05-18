package binarytree;

import org.w3c.dom.Node;

import java.util.ArrayList;
import java.util.List;

public class BinaryTree {

    private static class Node {
        Node left;
        Node right;
        int data;

        Node() {
            left = null;
            right = null;
            data = Integer.MIN_VALUE;
        }

        Node(int newData) {
            left = null;
            right = null;
            data = newData;
        }
    }

    private Node root;

    public void BinaryTree() {
        root = null;
    }

    public boolean lookUp(int data) {
        return lookUp(root, data);
    }

    private boolean lookUp(Node node, int data) {
        if (node == null)
            return (false);
        if (data == node.data)
            return (true);
        else if (data < node.data)
            return (lookUp(node.left, data));
        else
            return (lookUp(node.right, data));
    }

    public void insert(int data) {
        insert(root, data);
    }

    private Node insert(Node node, int data) {
        if (node == null)
            return new Node(data);
        else {
            if (data < node.data)
                node.left = insert(node.left, data);
            else
                node.right = insert(node.right, data);
        }
        return node;
    }

    public static void main(String[] args) {
        BinaryTree.Node root = new Node();
        root.right = new Node(3);
        root.left = new Node(1);

        // root = build123a();

        // Traversal calls
        List<Integer> list = inorderTraversal(root);
        System.out.println(list);
    }

    // size()

    // build123()
    public Node build123a() {
        root = new Node(2);
        root.left = new Node(1);
        root.right = new Node(3);
        return root;
    }

    // inorder Traversal
    static List<Integer> inorderTraversal(BinaryTree.Node root) {
        if (root == null)
            return new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        list.addAll(inorderTraversal(root.left));
        list.add(root.data);
        list.addAll(inorderTraversal(root.right));
        return list;
    }
}
