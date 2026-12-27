class Solution {
    public boolean isSafeToPlace(int rowIndex, int colIndex, char[][] board, int n){
        //queen can travel in 8 directions
        //we can eliminate 3 RHS, AND 2 up and down directions
        // mpw we only need to check left, top left n bottom left
        int row = rowIndex;
        int col = colIndex;

        //up
        while(row-1>=0){
            if(board[row-1][col] == 'Q'){
                return false;
            }
            row--;
        }

        row = rowIndex;
        col = colIndex;
        //topleft
        while(row-1>=0 && col-1>=0){
            if(board[row-1][col-1]=='Q'){
                return false;
            }
            row--;
            col--;
        }

        row = rowIndex;
        col = colIndex;
        //top right
         while(row-1>=0 && col+1<n){
            if(board[row-1][col+1]=='Q'){
                return false;
            }
            col++;
            row--;
        }

        return true;
    }
    public void solve(char[][] board, int n, int row,List<List<String>> ans){
        if(row>=n){
            //found a config
            List<String> config = new ArrayList<>();
            for(int i = 0; i<n; i++){
                config.add(new String(board[i]));
            }
            ans.add(config);
            return;
        }

        for(int i = 0; i<n ; i++){
            if(isSafeToPlace(row, i, board, n)){
                board[row][i]='Q';
                solve(board,n, row+1, ans);
                board[row][i]='.';
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];

        for(int i = 0; i<n; i++){
            Arrays.fill(board[i],'.');
        }
        List<List<String>> ans = new ArrayList<>();
        int row = 0;
        solve(board,n, row, ans);
        return ans;
    }
}