class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int col = matrix[0].length;
        int row = matrix.length;

        int start = 0;
        int end = (col *row)-1;

        while(start<=end){
            int mid = start + (end - start)/2;

            int rowIndex = mid/col;
            int colIndex = mid % col;

            int current = matrix[rowIndex][colIndex];

            if(current == target){
                return true;
            }
            else if(current < target){
                start = mid +1;
            }else{
                end = mid -1;
            }
        
        }
        return false;

    }
}