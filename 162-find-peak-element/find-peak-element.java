class Solution {
    public int findPeakElement(int[] nums) {
        int n = nums.length;
        if(n==1){
            return 0;
        }

        //Why check the boundaries separately because the first element has no left neighbour, and the last element has no right neighbour.
        if (nums[0] > nums[1]) {
            return 0;
        }

        if (nums[n - 1] > nums[n - 2]) {
            return n - 1;
        }

        // for(int i = 1; i<n-1; i++){
        //     if(nums[i]>nums[i+1] && nums[i]>nums[i-1]){
        //         return i;
        //     }
        // }
        // return -1;
        
        //using binary search
        int ans = -1;
        int start = 1;
        int end = nums.length -2;

        while(start<=end){
            int mid = start + (end-start)/2;
           
            if(nums[mid]>nums[mid+1] && nums[mid]>nums[mid-1]){
                ans = mid;
                return ans;
            }
            else if(nums[mid]>nums[mid-1]){
                start = mid+1;
            }else{
                end = mid -1;
            }
        }
       
        return -1;
    }
}