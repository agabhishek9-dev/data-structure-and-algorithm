package recursion;

//  Based on Pre - In - Post Technique

public class TowerOfHanoi {
    public static void main(String[] args) {
        int n =3;
        hanoi(n, 'A', 'B', 'C');
    }

    public static void hanoi(int n, char a, char b, char c){
        if(n==0) return;

        // n-1 disks from A to B via C
        hanoi(n-1, a,c,b);

        //  Largest disk from A to C
        System.out.println(a+"->"+c);

        //  n-1 disks from B to C via A
        hanoi(n-1, b,a,c);
    }
}


//  Ref : https://www.youtube.com/watch?v=hJmHJSyGAaI