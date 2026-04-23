public class MirrorBinaryTree {

    static Node generateTree(){
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);

        a.leftNode=b; a.rightNode=c;
        c.leftNode=d;

        return a;
    }
    static void mirrorTree(Node root){
        if(root==null) return;

        Node temp;
        temp = root.leftNode;
        root.leftNode = root.rightNode;
        root.rightNode = temp;

        mirrorTree(root.leftNode);
        mirrorTree(root.rightNode);
    }


    public static void main(String[] args) {
        Node root = generateTree();
        mirrorTree(root);
    }
}
