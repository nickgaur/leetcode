class Solution {
    public int[][] generateMatrix(int n) {
        int mat[][] = new int[n][n];
        int m = n;
        int p = 0;
        int q = 0;
        int t = 1;
        while (p < m && q < n) {
            // move right
            for (int i = q; i < n; i++) {
                mat[p][i] = t;
                t++;
            }
            p++;

            // move down
            for (int i = p; i < m; i++) {
                mat[i][n - 1] = t;
                t++;
            }
            n--;

            // move left
                for (int i = n-1; i >= q; i--) {
                    mat[m-1][i] = t;
                    t++;
                }
                m--;
            // move up
                for (int i = m - 1; i >= p; i--) {
                    mat[i][q] = t;
                    t++;
                }
                q++;
        }
        return mat;
    }
}