public class PathSum {
    static Node generateTree() {
        // Creating nodes
        Node a = new Node(5);  // Root
        Node b = new Node(4);  // Level 1 Left
        Node c = new Node(8);  // Level 1 Right
        Node d = new Node(11); // Level 2 Left
        Node e = new Node(13); // Level 2 Middle-Right
        Node f = new Node(4);  // Level 2 Far-Right
        Node g = new Node(7);  // Level 3 Left
        Node h = new Node(2);  // Level 3 Middle-Left
        Node i = new Node(1);  // Level 3 Far-Right

        // Connecting the structure
        a.leftNode = b;
        a.rightNode = c;

        b.leftNode = d;

        d.leftNode = g;
        d.rightNode = h;

        c.leftNode = e;
        c.rightNode = f;

        f.rightNode = i;

        return a;
    }
    static boolean checkPathAndTarget(Node root, int target) {
        if(root==null) return false;
       if(root.leftNode==null && root.rightNode==null){
           if(target==root.val) return true;
           else return false;
       }

        return checkPathAndTarget(root.leftNode, target- root.val) ||
        checkPathAndTarget(root.rightNode, target-root.val);
    }
    public static void main(String[] args) {
        Node root = generateTree();
        int target = 22;
        boolean res = checkPathAndTarget(root, target);
        System.out.println(res);

    }


}
