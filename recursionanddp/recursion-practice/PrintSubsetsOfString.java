package recursion;

public class PrintSubsetsOfString {
    public static void main(String[] args) {
        String s = "abc";
        subsets("", s, 0); 
    }

    private static void subsets(String ans, String s, int i) {

        if (i==s.length()) {
            System.out.print(ans+ " ");
            return;
        }

        char c = s.charAt(i);
        subsets(ans+c, s, i+1); // Pick
        subsets(ans, s, i+1); // Skip
    }  
}

//  Ref : https://www.youtube.com/watch?v=hJmHJSyGAaI
//  Logic Pick or Skip