class Solution {
    public int numRookCaptures(char[][] board) {
        int r = -1;
        int c = -1;
        for(int i = 0 ; i < 8 ; i++){
            for(int j = 0 ; j < 8 ; j++){
                if(board[i][j] == 'R'){
                    r = i;
                    c = j;
                    break;
                }
            }
            if(r != -1){
                break;
            }
        }
        int a = 0;
        for(int i = r+1 ; i < 8 ; i++){
            if(board[i][c] == 'B'){
                break;
            }
            else if(board[i][c] == 'p'){
                a++;
                break;
            }
        }
        for(int i = r-1 ; i >= 0 ; i--){
            if(board[i][c] == 'B'){
                break;
            }
            else if(board[i][c] == 'p'){
                a++;
                break;
            }
        }
        for(int i = c+1 ; i < 8 ; i++){
            if(board[r][i] == 'B'){
                break;
            }
            else if(board[r][i] == 'p'){
                a++;
                break;
            }
        }
        for(int i = c-1 ; i >= 0 ; i--){
            if(board[r][i] == 'B'){
                break;
            }
            else if(board[r][i] == 'p'){
                a++;
                break;
            }
        }
        return a;
    }
}