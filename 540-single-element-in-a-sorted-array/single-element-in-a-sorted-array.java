class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n = nums.length;
        int start = 0;
        int end = nums.length - 1;

        while(start<=end){
            int mid = start + (end - start)/2;

            //single element case
            if(start==end){
                return nums[start];
            }

            //more than one element
            int current = nums[mid];
            int prev = -1;
            if(mid-1>=0){
                prev = nums[mid-1];
            }

            int next = -1;
            if(mid+1<n){
                next = nums[mid+1];
            }


            if(prev!=current && next != current){
                return current;
            }
            
            if(prev!=current && next == current) {
                int startIndex = mid;
                if((startIndex&1)==1){
                    //odd--> ans is towards left
                    end = mid -1;

                }else{
                    //even-->ans towards right
                    start = mid + 1;
                }
            }
            else if(prev==current && next != current){
                int endIndex = mid;
                if((endIndex&1)==1){
                    //odd-->ans is in right
                    start = mid+1;
                }else{
                    //even-->ans is towards left
                    end = mid - 1;
                }
            }
            
        }
        return -1;
    }
}