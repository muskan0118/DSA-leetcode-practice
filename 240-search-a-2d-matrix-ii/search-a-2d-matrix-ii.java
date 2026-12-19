class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int col = matrix[0].length;
        int row = matrix.length;

        int rowIndex = 0;
        int colIndex = col -1;

        while(rowIndex<row && colIndex>=0){
            int current = matrix[rowIndex][colIndex];
            if(current==target){
                return true;
            }
            else if(current>target && colIndex>=0){
                colIndex--;
            }
            else if(current<target && rowIndex<row){
                rowIndex++;
            }
        }

        return false;
    }
}