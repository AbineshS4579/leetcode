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
    public List<List<Integer>> levelOrder(TreeNode r) {
    List<List<Integer>> l=new ArrayList<>();
    Queue<TreeNode> q=new ArrayDeque<>();
        if(r==null)return l;
        q.add(r);
        while(!q.isEmpty()){
        List<Integer> li=new ArrayList<>();
            int si=q.size();
            for(int i=0;i<si;i++){
                TreeNode t=q.poll();
                li.add(t.val);
                if(t.left!=null)q.add(t.left);
                if(t.right!=null)q.add(t.right);
            }
            l.add(li);
        }
        return l;
    }
}