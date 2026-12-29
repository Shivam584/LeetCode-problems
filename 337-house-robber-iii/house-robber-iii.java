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
    int rob (TreeNode root, Map<TreeNode,Integer> mp)
    {
         if(root==null)
            return 0;
        if(mp.containsKey(root))
            return mp.get(root);
        int ans=root.val;
        if(root.left!=null)
            ans+=rob(root.left.left,mp)+rob(root.left.right,mp);
        if(root.right!=null)
            ans+=rob(root.right.left,mp)+rob(root.right.right,mp);
        ans=Math.max(ans,rob(root.left,mp)+rob(root.right,mp));

        mp.put(root,ans);
        return ans;
    }
    public int rob(TreeNode root) {
    Map<TreeNode, Integer> mp = new HashMap<>();
    return rob(root,mp);
    }
}