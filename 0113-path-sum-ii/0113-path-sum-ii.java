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
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        fun(root , targetSum , 0);
        return result;
    }
    
    List<Integer> list = new ArrayList<>();
    public void fun(TreeNode root , int targetSum , int sum ){
        if(root == null) return;

        sum += root.val;
        list.add(root.val);

        if(root.left == null && root.right == null){
            if(sum == targetSum){
            result.add(new ArrayList<>(list));
            }
        }
        else{
        fun(root.left , targetSum , sum);
        fun(root.right , targetSum , sum);
        }
        
        list.remove(list.size() - 1);

    }
}