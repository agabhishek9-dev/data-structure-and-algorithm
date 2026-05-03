

import java.util.ArrayList;

public class AddingOne {
    public static void main(String[] args) {
        int[] num = {5, 6, 7, 8};

        int size = num.length - 1;
        int actualNum = 0;
        int multiple=1;

        while (size >= 0) {
            int temp = num[size];
            actualNum=actualNum+(temp*multiple);
            multiple=multiple*10;
            size--;
        }

        System.out.println("Actual num : "+actualNum);

        int newActualNum = actualNum+1;
        System.out.println("New actual Num : "+newActualNum);

        ArrayList<Integer> newAL = new ArrayList<>();

        while(newActualNum>0){
            int i = newActualNum % 10;
            newAL.add(i);

        }
    }
}
// INCOMPLETE
