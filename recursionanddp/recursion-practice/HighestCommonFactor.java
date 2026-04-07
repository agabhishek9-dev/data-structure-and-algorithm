package recursion;


//  ----------------------------------- BAD Time Complexity (Using normal for loop) -------------------------------------------

// public class HighestCommonFactor {
//     public static void main(String[] args) {
//         int a =12;
//         int b = 16;

//         int hcf=1;

//         for(int i=1;i<=Math.min(a, b);i++){
//             if(a%i==0 && b%i==0) {
//                 hcf = i;
//             }
//         }        
//           System.out.println("HCF is : "+hcf);
//     }
// }


//  ----------------------------------- Good Time Complexity (Using Recursion) -------------------------------------------

public class HighestCommonFactor {
    public static void main(String[] args) {
        int a = 12;
        int b =16;

        System.out.println("HCF : " + getHCF(a,b));
    }

    public static int getHCF(int a, int b){
        if(a==0) return b;
        return getHCF(b%a, a);
    }
}

// Doubt : What is numbers are reversed (instead of (a,b) we take (b,a) ? 
// Ans : a%b = a (if a<b) --> it will fall back to (a,b)
// https://www.youtube.com/watch?v=UTutbbpOLgE&list=LL&index=4&t=1144s

//  Ref : GeeksForGeeks : https://www.youtube.com/watch?v=UTutbbpOLgE&list=LL&index=4&t=1144s
