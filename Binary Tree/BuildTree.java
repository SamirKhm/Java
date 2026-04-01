import java.util.LinkedList;
import java.util.Queue;
public class BuildTree{


    // representation of a binary tree using array
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }

    // build tree from array
    static class BinaryTree{
        static int idx=-1;

        public static Node buildTree(int nodes[]){
            idx++;
            if(nodes[idx]==-1){
                return null;
            }

            Node newNode=new Node(nodes[idx]);
            newNode.left=buildTree(nodes);
            newNode.right=buildTree(nodes);

            return newNode;
        }
    }

    // level order traversal
    public static void levelOrder(Node root){
        if(root==null){
            return;
        }
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        q.add(null); // level separator

        while(!q.isEmpty()){
            Node currNode=q.remove();
            if(currNode==null){
                System.out.println();
                if(q.isEmpty()){
                    break;
            }
            else{
                q.add(null);

            }
            }
            else{
                System.out.print(currNode.data+" ");
                if(currNode.left!=null){
                    q.add(currNode.left);
                }
                if(currNode.right!=null){
                    q.add(currNode.right);
                }

            }
        }
        
    }

    // pre order, post order, in order traversal
    public static void preOrder(Node root){ // O(n)
        if(root==null){
            return;
        }
        System.out.print(root.data+" ");
        preOrder(root.left);
        preOrder(root.right);
    }

    // post order, in order traversal
    public static void postOrder(Node root){ // O(n)
        if(root==null){
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data+" ");
    }
    // in order traversal
    public static void inOrder(Node root){ // O(n)
        if(root==null){
            return;
        }
        inOrder(root.left);
        System.out.print(root.data+" ");
        inOrder(root.right);
    }

    // height of the tree
    public static int height(Node root){ // in terms of nodes, O(n)
        if(root==null){
            return 0;
        }

        int leftHeight=height(root.left);
        int rightHeight=height(root.right);
        int myHeight=Math.max(leftHeight, rightHeight)+1;
        return myHeight;
    }

    // count number of nodes in the tree
    public static int countNodes(Node root){ // O(n)
        if(root==null){
            return 0;
        }
        int leftCount=countNodes(root.left);
        int rightCount=countNodes(root.right);
        int myCount=leftCount+rightCount+1;
        return myCount;
    }

    // sum of all nodes in the tree
    public static int sumOfNodes(Node root){ // O(n)
        if(root==null){
            return 0;
        }
        int leftSum=sumOfNodes(root.left);
        int rightSum=sumOfNodes(root.right);
        int mySum=leftSum+rightSum+root.data;
        return mySum;
    }

    // diameter of the tree
    public static int diameter(Node root){ // O(n^2) because for each node we are calculating height which is O(n)
        if(root==null){
            return 0;
        }
        int leftDiameter=diameter(root.left);
        int rightDiameter=diameter(root.right);
        int selfDiameter=height(root.left)+height(root.right)+1;

        return Math.max(selfDiameter, Math.max(leftDiameter, rightDiameter));

    }

    // diameter of the tree optimized
    static class TreeInfo{
        int diameter;
        int height;

        TreeInfo(int diameter, int height){
            this.diameter=diameter;
            this.height=height;
        }

    }

    // diameter of the tree optimized
    public static TreeInfo diameterOptimized(Node root){
        if(root==null){
            return new TreeInfo(0, 0);
        }

        TreeInfo leftInfo=diameterOptimized(root.left);
        TreeInfo rightInfo=diameterOptimized(root.right);
        int diameter=Math.max(Math.max(leftInfo.diameter, rightInfo.diameter), leftInfo.height+rightInfo.height+1);
        int height=Math.max(leftInfo.height, rightInfo.height)+1;
        return new TreeInfo(diameter, height);

    }    


    public static void main(String[] args) {
        int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};  

     
        // BinaryTree tree=new BinaryTree();


        Node root = BinaryTree.buildTree(nodes);  // build once

        System.out.println("Preorder Traversal:");
        preOrder(root);  // use same root
        System.out.println("\nInorder Traversal:");
        inOrder(root);   // use same root
        System.out.println("\nPostorder Traversal:");
        postOrder(root); // use same root
        System.out.println("\nLevelorder Traversal:");
        levelOrder(root); // use same root
        System.out.println("\nHeight of the tree: "+height(root)); // use same root
        System.out.println("Number of nodes in the tree: "+countNodes(root)); // use same root
        System.out.println("Sum of all nodes in the tree: "+sumOfNodes(root)); // use same root
        System.out.println("Diameter of the tree: "+diameter(root)); // use same root
 
    }
}