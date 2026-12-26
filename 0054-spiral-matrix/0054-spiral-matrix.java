class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int p = 0;
        int q = 0;
        List<Integer> res = new ArrayList<>();
        while(p < m && q < n){
            // move right
            for(int i = p ; i < n; i++){
                res.add(matrix[p][i]);
            }
            p++;
            // move down
            for(int i = p ; i < m ; i++){
                res.add(matrix[i][n - 1]);
            }
            n--;
            if(p < m){
                // move left
                for(int i = n-1; i >= q; i--){
                    res.add(matrix[m-1][i]);
                }
                m--;
            }
            if(q < n){
                // move up
                for(int i = m - 1; i >= p; i--){
                    res.add(matrix[i][q]);
                }
                q++;
            }
        }
        return res;
    }
}