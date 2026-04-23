

public class PreOrderInOrderPostOrderTraversal {        // These 3 types of traversal is DFS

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
    static void printNodesPreorder(Node root){
        if(root==null) return;;

        System.out.print(root.val +" ");
        printNodesPreorder(root.leftNode);
        printNodesPreorder(root.rightNode);
    }
    static void printNodesInorder(Node root){
        if(root==null) return;;

        printNodesInorder(root.leftNode);
        System.out.print(root.val +" ");
        printNodesInorder(root.rightNode);
    }
    static void printNodesPostorder(Node root){
        if(root==null) return;

        printNodesPostorder(root.leftNode);
        printNodesPostorder(root.rightNode);
        System.out.print(root.val +" ");
    }

    public static void main(String[] args) {
        Node root = generateTree();
        System.out.println("--- Printing : PreOrder ---");  // Root-L-R (Root-Left-Right)
        printNodesPreorder(root);
        System.out.println();

        System.out.println("--- Printing : InOrder ---");   // L-Root-R
        printNodesInorder(root);
        System.out.println();

        System.out.println("--- Printing : PostOrder ---"); // L-R-Root
        printNodesPostorder(root);
    }
}
