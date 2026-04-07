package recursion;

import java.util.HashMap;
import java.util.Map;

public class UniquePaths {
    public static void main(String[] args) {
        int row = 51;
        int  column = 9;
        Map<Cell, Integer> map = new HashMap<>();
        System.out.println("Total paths are : "+ getPaths(row, column, map));
    }

    public static class Cell{
        int r;
        int c;

        Cell(int r, int c){
            this.c=c;
            this.r=r;
        }
    }

    public static int getPaths(int r, int c,  Map<Cell, Integer> map){
        if(r==0 || c==0) return 0;
        if(r==1 || c==1) return 1;

        if(map.containsKey(new Cell(r,c))){
            return map.get(new Cell(r,c));
        } else {
            int temp = (getPaths(r-1, c, map) + getPaths(r, c-1, map));
            map.put((new Cell(r, c)), temp);
            return temp;
        }
    }
}

