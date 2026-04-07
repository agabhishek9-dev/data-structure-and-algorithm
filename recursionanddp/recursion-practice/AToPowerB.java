package recursion;

import java.util.Scanner;

public class AToPowerB {
    public static void main(String[] args) {   
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base : ");
        int a = sc.nextInt();

        System.out.print("Enter power : ");
        int b = sc.nextInt();

        System.out.println("------Result : "+ getProduct(a,b));
    }

    public static int getProduct(int a, int b){
        if(b==0) return 1; 
        return a * getProduct(a, b-1);        
    }

}
