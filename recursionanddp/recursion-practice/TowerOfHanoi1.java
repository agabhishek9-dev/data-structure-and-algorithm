package recursion;

public class TowerOfHanoi1 {
    public static void main(String[] args) {
        int n=4;
        hanoi(n, 'A', 'B', 'C');
    }

    static void hanoi(int n, char src, char helper, char dest){

        if(n==0) return;

        hanoi(n-1, src, dest, helper);

        System.out.println(src+"-->"+dest);

        hanoi(n-1, helper, src, dest);
    }

}
