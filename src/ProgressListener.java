public interface ProgressListener {
    // vùng của C đang được tính: hàng [r0, r1), cột [c0, c1)
    void onRegion(int r0, int r1, int c0, int c1);
}