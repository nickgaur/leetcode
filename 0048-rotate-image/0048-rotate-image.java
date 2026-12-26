class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        // transpose of a matrix
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // swap the col
        int i =0;
        int j = n-1;
        while(i < j){
            for(int k = 0;k < n; k++){
                int temp = matrix[k][i];
                matrix[k][i] = matrix[k][j];
                matrix[k][j] = temp;
            }
            i++;
            j--;
        }
    }
}