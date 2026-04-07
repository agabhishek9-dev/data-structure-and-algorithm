package recursion;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class GenerateParenthesis1 {

    static void getStrings(int  n){
        int idx=1;
        List<String> pair = new ArrayList<>();
        Stack<Character> stk = new Stack<>();
        getPairs(n, idx, stk, pair);
    }

    static void getPairs(int n, int idx, Stack<Character> stk, List<String> pair ){

//        getPairs();

    }

    public static void main(String[] args) {
        int n = 3;
        getStrings(n);
    }
}
