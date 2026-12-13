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
    class Pair {
        TreeNode node;
        int level;
        Pair(TreeNode node, int level) {
            this.node =node;
            this.level = level;
        }
    }
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        if(root == null) return list;
        Queue<Pair> q = new LinkedList<>();
        HashSet<Integer> set = new HashSet<>();
        q.add(new Pair(root, 0));
        list.add(root.val);
        set.add(0);
        while(!q.isEmpty()) {
            Pair curr = q.poll();
            TreeNode node = curr.node;
            int level = curr.level;
            if(node.right != null) {
                if(!set.contains(level + 1)) {
                    list.add(node.right.val);
                    set.add(level + 1);
                }
                q.add(new Pair(node.right, level + 1));
            }
            if(node.left != null) {
                if(!set.contains(level + 1)) {
                    list.add(node.left.val);
                    set.add(level + 1);
                }
                q.add(new Pair(node.left, level + 1));
            }
        }
        return list;
        
    }
}