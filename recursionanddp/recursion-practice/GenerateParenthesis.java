package recursion;

public class GenerateParenthesis {
    public static void main(String[] args) {
        int c1=0;
        int c2=0;
        System.out.println("----------------------------------------");
        generateParenthesis("(", c1, c2);
    }
        
    public static void generateParenthesis(String ans, int c1, int c2){

        if(c1==c2 && c1==3){
            System.out.println(ans);
            return ;
        }
        
        for(int i=0;i<ans.length();i++){
            if(ans.charAt(i)=='('){
                c1++;
            } else if (ans.charAt(i)==')'){
                c2++;
            }
        }      
       

        generateParenthesis(ans+"(", c1, c2);
        generateParenthesis(ans+")", c1, c2);
    }

}

//  DO IT AGAIN (SKIPPED) : https://www.youtube.com/watch?v=hJmHJSyGAaI