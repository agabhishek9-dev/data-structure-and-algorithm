public class IdenticalTrees {
    static Node generateTree1(){
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);

        a.leftNode=b; a.rightNode=c;
        b.leftNode=d;

        return a;
    }
    static Node generateTree2(){
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);

        a.leftNode=b; a.rightNode=c;
        b.leftNode=d;

        return a;
    }
    static boolean checkIdenticalTree(Node root1, Node root2){
        // 1. Handle Nulls (You fixed these!)
        if (root1 == null && root2 == null) return true;
        if (root1 == null || root2 == null) return false; // since null is check for both above, this statement means only one is null and other is not and that one null can be root1 or root2

        // 2. Check current value
        if (root1.val != root2.val) return false;

        // 3. Recurse down both sides simultaneously
        return checkIdenticalTree(root1.leftNode, root2.leftNode) &&
                checkIdenticalTree(root1.rightNode, root2.rightNode);
    }

    public static void main(String[] args) {
        Node root1 = generateTree1();
        Node root2 = generateTree2();

        boolean res = checkIdenticalTree(root1, root2);
        System.out.println(res);
    }
}
