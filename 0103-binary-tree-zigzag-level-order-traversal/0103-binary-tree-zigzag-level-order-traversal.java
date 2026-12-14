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
       public  void zigZagLevelorder(TreeNode root,List<List<Integer>>list2) {                   //
        ArrayList<Integer> list = new ArrayList<>();
        if (root == null) {
            return;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        int count = 1;
        while (!q.isEmpty()) {
            TreeNode currNode = q.remove();

            if (currNode == null) {
                if(count%2!=0){
                    list2.add(new ArrayList<>(list));
                }
                else {
                    Collections.reverse(list);
                    list2.add(new ArrayList<>(list));
                }
                count++;
                list.clear();
                if (q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                list.add(currNode.val);
                if (currNode.left != null) {
                    q.add(currNode.left);
                }
                if (currNode.right != null) {
                    q.add(currNode.right);
                }
            }
        }
    }

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
         List<List<Integer>> list2 = new ArrayList<>();
        zigZagLevelorder(root,list2);
        return list2;

    }
}


