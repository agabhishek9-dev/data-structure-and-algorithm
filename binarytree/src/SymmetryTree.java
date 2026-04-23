
public class SymmetryTree {
    static Node generateTree(){
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(2);
        Node d = new Node(3);
        Node e = new Node(4);
        Node f = new Node(4);
        Node g = new Node(3);

        a.leftNode=b; a.rightNode=c;
        b.leftNode=d; b.rightNode=e;
        c.leftNode=f; c.rightNode=g;

        return a;
    }
    static boolean checkIdenticalTree(Node root){
        if(root.leftNode==null && root.rightNode==null) return true;
        if(root.leftNode==null || root.rightNode==null) return false;

        if(root.leftNode.val != root.rightNode.val) return false;
        return checkIdenticalTree(root.leftNode) && checkIdenticalTree(root.rightNode);
    }

    public static void main(String[] args) {
        Node root = generateTree();
        boolean res = checkIdenticalTree(root);
        System.out.println(res);
    }
}
