class Solution {
    public int findMax(int[][]nums, int row, int col, int mid){
        int ans = -1;
        int index = -1;
        for(int i = 0; i<row; i++){
            if(nums[i][mid]>ans){
                ans = nums[i][mid];
                index = i;
            }
        }
        return index;
    }

    public int[] findPeakGrid(int[][] mat) {

        int row = mat.length;
        int col = mat[0].length;

        int start = 0;
        int end = col -1;
        while(start<=end){
            int mid = start + (end - start)/2;

            int max = findMax(mat,row,col,mid);
            int current = mat[max][mid];

            int left = mid-1>=0 ? mat[max][mid-1] : -1;
            int right = mid+1<col ? mat[max][mid+1] : -1;

            if(current>left && current > right){
                return new int[]{max,mid};
            }
            else if(current<left){
                end = mid -1;
            }else{
                start = mid +1;
            }
        }

        return new int[]{-1,-1};


        //BRUTE FORCE
        // int row = mat.length;
        // int col = mat[0].length;
        // int[] ans = {-1,-1};
        
        // for(int i = 0; i< row; i++){
        //     for(int j = 0; j<col; j++){
        //         int current = mat[i][j];

        //         boolean up = (i == 0 || current > mat[i-1][j]);
        //         boolean down = (i == row-1 || current > mat[i+1][j]);
        //         boolean left = (j == 0 || current > mat[i][j-1]);
        //         boolean right = (j == col-1 || current > mat[i][j+1]);

        //         if(up && down && left && right) {
        //             return new int[]{i, j};
        //         }

        //         // if(i+1<row && current > mat[i+1][j] &&
        //         //    i-1>=0 && current > mat[i-1][j] &&
        //         //    j-1>=0 && current > mat[i][j-1] &&
        //         //    j+1<col && current >mat[i][j+1]){
                    
        //         //     ans[0] = i;
        //         //     ans[1] = j;
        //         //     return ans;
        //         // }
        //     }
        // }
        // return ans;

    }
}