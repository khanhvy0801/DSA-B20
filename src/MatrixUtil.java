import java.util.Random;

public class MatrixUtil {
    // cùng seed thì ra cùng ma trận, giá trị từ -10 đến 10
    public static int[][] randomInt(int rows, int cols, long seed) {
        Random r = new Random(seed);
        int[][] x = new int[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                x[i][j] = r.nextInt(21) - 10;
        return x;
    }

    public static double[][] toDouble(int[][] x) {
        double[][] y = new double[x.length][x[0].length];
        for (int i = 0; i < x.length; i++)
            for (int j = 0; j < x[0].length; j++)
                y[i][j] = x[i][j];
        return y;
    }

    // sai số lớn nhất giữa hai ma trận cùng kích thước
    public static double maxError(double[][] x, double[][] y) {
        double max = 0;
        for (int i = 0; i < x.length; i++)
            for (int j = 0; j < x[0].length; j++)
                max = Math.max(max, Math.abs(x[i][j] - y[i][j]));
        return max;
    }
}