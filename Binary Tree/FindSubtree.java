public class FindSubtree {

    static boolean isIdentical(Node node,Node subRoot){
        // if both nodes are null then they are identical
        if(node ==null && subRoot==null){
            return true;
        }
        // if one of the nodes is null and the other is not null then they are not identical
        else if(node==null || subRoot==null || node.data!=subRoot.data){
            return false;
        }
        // check in left and right subtree
        if(!isIdentical(node.left, subRoot.left)){
            return false;
        }
        if(!isIdentical(node.right, subRoot.right)){
            return false;
        }
        return true;

    }

    static boolean isSubTree(Node root,Node subRoot){
        if(root==null){
            return false;
        }
        // isSubTree is true if the trees are identical or if the left subtree is a subtree or if the right subtree is a subtree
        // check if the trees are identical , identical means same structure and same node values
        if(root.data==subRoot.data){
            if(isIdentical(root, subRoot)){
                return true;
            }
        }
        // check in left and right subtree
        boolean leftAns=isSubTree(root.left, subRoot);
        boolean rightAns=isSubTree(root.right, subRoot);
        return leftAns || rightAns;
    }
    
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    public static void main(String[] args) {
            Node root=new Node(1);
            root.left=new Node(2);
            root.right=new Node(3);
            root.left.left=new Node(4);
            root.left.right=new Node(5);
            root.right.left=new Node(6);
            root.right.right=new Node(7);

            Node subRoot=new Node(2);
            subRoot.left=new Node(4);
            subRoot.right=new Node(5);

            System.out.println(isSubTree(root, subRoot));
        }
    
}
