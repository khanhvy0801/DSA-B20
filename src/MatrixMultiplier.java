public interface MatrixMultiplier {
    String name();
    int[][] multiply(int[][] a, int[][] b, long budgetBytes, ProgressListener listener);
    double[][] multiply(double[][] a, double[][] b, long budgetBytes, ProgressListener listener);
    long scratchBytesUsed();
}