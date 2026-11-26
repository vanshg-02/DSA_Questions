class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m = mat.length;
        int n = mat[0].length;
        if (r * c != m * n) {
            return mat;
        }
        int[][] ans = new int[r][c];
        int a = 0, s = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                ans[i][j] = mat[a][s];
                s++;
                if (s == n) {
                    s = 0;
                    a++;
                }
            }
        }
        return ans;
    }
}
