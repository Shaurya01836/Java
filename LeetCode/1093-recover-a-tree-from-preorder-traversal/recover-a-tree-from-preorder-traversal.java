/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {

    int i = 0 ; 

    TreeNode dfs(String traversal, int depth) {
        int j = i, count = 0;

        while (traversal.length() > j && traversal.charAt(j) == '-') {
            count++;
            j++;
        }

        if (count != depth || j == traversal.length()) {
            return null;
        }

        int val = 0;

        while (traversal.length() > j && traversal.charAt(j) != '-') {
            val = (val * 10) + (traversal.charAt(j) - '0');
            j++;
        }

        i = j ; 

        TreeNode root = new TreeNode(val) ; 

        root.left = dfs(traversal , depth + 1) ; 
        root.right = dfs(traversal , depth + 1) ; 

        return root ; 

    }

    public TreeNode recoverFromPreorder(String traversal) {
        return dfs(traversal, 0);
    }
}