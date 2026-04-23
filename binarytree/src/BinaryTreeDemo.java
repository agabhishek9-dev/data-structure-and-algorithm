
class Node{
    int val;
    Node leftNode;
    Node rightNode;

    public Node(int val) {
        this.val = val;
    }
}

public class BinaryTreeDemo {
    static Node generateTree(){
        Node a = new Node(3);
        Node b = new Node(4);
        Node c = new Node(2);
        Node d = new Node(-1);
        Node e = new Node(1);
        Node f = new Node(6);
        Node g = new Node(9);

        a.leftNode=b; a.rightNode=c;
        b.leftNode=d; b.rightNode=e;
        c.leftNode=f; c.rightNode=g;

        return a;
    }
    static void printNodes(Node root){
        if(root==null) return;;

        System.out.print(root.val +" ");
        printNodes(root.leftNode);
        printNodes(root.rightNode);
    }
    static int countNodes(Node root){
        if(root==null) return 0;
        return 1+countNodes(root.leftNode)+countNodes(root.rightNode);
    }
    static int sumBinaryTree(Node root){
        if(root==null) return 0;

        return root.val
                +sumBinaryTree(root.leftNode)
                +sumBinaryTree(root.rightNode);
    }
    static int findMaxValue(Node root){
        if(root==null) return Integer.MIN_VALUE;

        return Math.max(root.val,(Math.max(
                findMaxValue(root.leftNode)
                , findMaxValue(root.rightNode))));
    }
    static int findLevelOfBT(Node root){
        if(root==null) return 0;

        return 1+Math.max(findLevelOfBT(root.leftNode)
        , findLevelOfBT(root.rightNode));
    }

    public static void main(String[] args) {

        Node root = generateTree();

        printNodes(root);

        int totNodes = countNodes(root);
        System.out.println();
        System.out.println("Total Nodes in Binary Tree : "+totNodes);

        int totSum = sumBinaryTree(root);
        System.out.println("Total Sum of Binary Tree : "+totSum);

        int maxValue = findMaxValue(root);
        System.out.println("Max value Node in Binary Tree : "+maxValue);

        int totLevels = findLevelOfBT(root);
        System.out.println("Total levels in Binary Tree : "+totLevels);
    }
}
