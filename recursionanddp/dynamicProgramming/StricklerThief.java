package dynamicProgramming;

public class StricklerThief {
    public static void main(String[] args) {
        int arr[] = {6, 7, 1, 30, 8, 2, 4};
        System.out.println("---------"+loot(arr, 0));
    }

    public static int loot(int arr[], int i){
        if(i>=arr.length) return 0;

        int pick = arr[i]+loot(arr, i+2);
        int skip = loot(arr, i+1);

        return Math.max(pick, skip);
    }
}


//  Important concept (alternative aproach - Tabulation) : https://www.youtube.com/watch?v=NCzwXEutr30&list=PLqM7alHXFySGwOTADxwHrgH8m_XpgrB-k&index=30