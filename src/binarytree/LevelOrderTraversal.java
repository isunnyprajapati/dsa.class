package binarytree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import binarytree.Traversals;
import static binarytree.Traversals.preorderTraversal;

public class LevelOrderTraversal {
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
        // levelOrderTraversal call
        List<List<Integer>> list = levelOrderTraversal(root);
        System.out.println(list);
    }

    // levelOrderTraversal
    static List<List<Integer>> levelOrderTraversal(TreeNode root) {
        List<List<Integer>> finalList = new ArrayList<>();
        if (root == null) return finalList;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            List<Integer> subList = new ArrayList<>();
            int level = q.size();
            for (int i = 0; i < level; i++) {
                subList.add(q.peek().data);
                if (q.peek().left != null) q.add(q.peek().left);
                if (q.peek().right != null) q.add(q.peek().right);
                q.remove();
            }
            finalList.add(subList);
        }
        return finalList;
    }
}
