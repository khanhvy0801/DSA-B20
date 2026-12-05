public class ReferenceMultiplier implements MatrixMultiplier {
    public String name() { return "Reference i-j-k"; }
    public long scratchBytesUsed() { return 0; }

    public int[][] multiply(int[][] a, int[][] b, long budget, ProgressListener l) {
        check(a[0].length, b.length);
        int m = a.length, n = b.length, p = b[0].length;
        int[][] c = new int[m][p];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < p; j++) {
                if (l != null) l.onRegion(i, i + 1, j, j + 1);
                for (int k = 0; k < n; k++)
                    c[i][j] += a[i][k] * b[k][j];
            }
        return c;
    }

    public double[][] multiply(double[][] a, double[][] b, long budget, ProgressListener l) {
        check(a[0].length, b.length);
        int m = a.length, n = b.length, p = b[0].length;
        double[][] c = new double[m][p];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < p; j++) {
                if (l != null) l.onRegion(i, i + 1, j, j + 1);
                for (int k = 0; k < n; k++)
                    c[i][j] += a[i][k] * b[k][j];
            }
        return c;
    }

    private void check(int aCols, int bRows) {
        if (aCols != bRows)
            throw new IllegalArgumentException(
                "Số cột của A (" + aCols + ") khác số hàng của B (" + bRows + ")");
    }
}