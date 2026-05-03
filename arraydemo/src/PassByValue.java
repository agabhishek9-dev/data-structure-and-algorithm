package dsa.arraydemo;


public class PassByValue {
    public static void main(String[] args) {
        // --- CASE 1: PRIMITIVE (int) ---
        int x = 10;
        changePrimitive(x);
        System.out.println("Primitive x after method call: " + x);

        // --- CASE 2: OBJECT/ARRAY (int[]) ---
        int[] arr = {10, 20, 30};
        changeArray(arr);
        System.out.println("Array first element after method call: " + arr[0]);
    }

    // Method for Primitive
    public static void changePrimitive(int x) {
        x = 20; // Only changes the local "copy"
    }

    // Method for Array
    public static void changeArray(int[] arr) {
        arr[0] = 99; // Reaches into the actual memory "address" and changes it
    }
}
