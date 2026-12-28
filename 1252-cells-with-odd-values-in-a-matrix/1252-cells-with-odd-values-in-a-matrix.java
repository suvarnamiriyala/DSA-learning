class Solution {
    public int oddCells(int m, int n, int[][] indices) {
        int[][] mat = new int[m][n];
        for(int i =  0 ; i < mat.length ; i++){
            for(int j = 0 ; j < mat[0].length ; j++){
                mat[i][j] = 0;
            }
        }
        for(int k = 0 ; k < indices.length ; k++){
            for(int l = 0 ; l < n ; l++){
                mat[indices[k][0]][l]++;
            }
            for(int l = 0 ; l < m ; l++){
                 mat[l][indices[k][1]]++;
            }
        }
        int c = 0;
        for(int i = 0 ; i < m ; i++){
            for(int j = 0 ; j < n ; j++){
                if(mat[i][j]%2 != 0){
                    c++;
                }
            }
        }
        return c;
    }
}