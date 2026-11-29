/*
class Node {
    int data;
    Node left, right;

    Node(int val)
    {
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    public int height(Node root) {
        // code here
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        int i=0;
        while(!q.isEmpty()){
            int size = q.size();
            for(int j=0;j<size;j++){
                Node temp = q.poll();
                if(temp.left!=null) q.add(temp.left);
                if(temp.right!=null) q.add(temp.right);
            }
            i++;
        }
        return i-1;
    }
}