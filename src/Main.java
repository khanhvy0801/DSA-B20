import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        MatrixMultiplier ref = new ReferenceMultiplier();
        int[][] a = {{1, 2}, {3, 4}};
        int[][] b = {{5, 6}, {7, 8}};
        int[][] expected = {{19, 22}, {43, 50}};

        int[][] c = ref.multiply(a, b, 0, null);
        System.out.println("Test 2x2: " + (Arrays.deepEquals(c, expected) ? "PASS" : "FAIL"));

        try {
            ref.multiply(new int[2][3], new int[2][2], 0, null);
            System.out.println("Test sai kích thước: FAIL");
        } catch (IllegalArgumentException e) {
            System.out.println("Test sai kích thước: PASS");
        }
    }
}