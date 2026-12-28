class Solution {
    public boolean isSafeToPlace(int i, int row, int col, char[][] board){
        int rowIndex = 0;
        int colIndex=0;
        //row check
        while(rowIndex<board.length){
            if(board[rowIndex][col]==(char)(i + '0')){
                return false;
            }
            rowIndex++;
        }

        //col check
        while(colIndex<board.length){
            if(board[row][colIndex]==(char)(i + '0')){
                return false;
            }
            colIndex++;
        }

        rowIndex = row - row%3;
        colIndex = col - col%3;

        for(int l = rowIndex; l<rowIndex+3; l++){
            for(int m = colIndex; m<colIndex+3; m++){
                if(board[l][m]==(char)(i + '0')){
                    return false;
                }
            }
        }
        return true;

    }
    public boolean solve(int row, int col, char[][] board){
         // All cells processed
        if(row == 9){
            return true;
        }

        // Move to next row
        if(col == 9){
            return solve(row + 1, 0, board);
        }

        // Already filled cell
        if(board[row][col] != '.'){
            return solve(row, col+1, board);
        }
           

        //check fro numbers 1-9
        for(int i = 1; i<=9; i++){
            if(isSafeToPlace(i,row,col,board)){
                board[row][col] = (char)(i + '0');

                if(solve(row,col+1,board)){
                    return true;
                }

                //backtrack
                board[row][col] = '.';
            }
        }

        return false;
        
    }
    public void solveSudoku(char[][] board) {
        int row =0;
        int col =0;
        solve(row,col,board);
    }
}