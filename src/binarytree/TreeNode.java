package binarytree;

import linkedlist.Node;

public class TreeNode {

    public int data; // the data value
    public TreeNode left; // the reference to the left Node in the linked list
    public TreeNode right; // the reference to the right Node in the linked list (for DLL)

    // constructors
    public TreeNode(){
        this.data = 0; // Initialize data with 0
        this.left = null; // Initialize left with null
        this.right = null; // Initialize right with null (for DLL)
    }
    public TreeNode(int data) {
        this.data = data; // Initialize data with the provided value
        this.left = null; // Initialize left as null since it's the end of the list
        this.right = null; // Initialize left as null since it may br the start of the list (in DLL)
    }
    public TreeNode(int data, TreeNode left) {
        this.data = data; // Initialize data with the provided value
        this.left = left; // Initialize left with the provided reference
        this.right = null; // Initialize right with null
    }
    public TreeNode(int data, TreeNode left, TreeNode right){
        this.data = data; // Initialize data with the provided value
        this.left = left; // Initialize left with the provided reference
        this.right = right; // Initialize right with the provided reference (for DLL)
    }
}
