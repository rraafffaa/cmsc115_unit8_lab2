public class NumberProgram {

    // Returns the sum of all values in the array.
    public static int findResult(int[] values) {
        int result = 0;
        for (int value : values) {
            result += value;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("Test the program using the JUnit tests");
    }
}
