public class NumberProgram {

    // Returns the largest integer in the array.
    public static int findResult(int[] values) {
        int max = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] > max) {
                max = values[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println("Test the program using the JUnit tests");
    }
}
