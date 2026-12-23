class Solution {
    public void solve(int[] nums, int index,List<Integer> subset,List<List<Integer>> ans){
        if(index>=nums.length){
            //this stores the refence like when u backtrack toh woh empty ho jata hai na, toh it stores that
            //ans.add(subset);
            // when we use new woh ek naya list ke tarah store krta hai
            ans.add(new ArrayList<>(subset));
            return;
        }

        //include
        int current = nums[index];
        subset.add(nums[index]);
        solve(nums,index+1, subset,ans);

        //backtrack
        subset.remove(subset.size()-1);

        //exclude
        while(index+1<nums.length && nums[index]==nums[index+1]){
            index++;
        }
        solve(nums,index+1,subset,ans);
        // for(int i = index; i<nums.length; i++){
        //     if(current==nums[i]){
        //         index++;
        //     }
        // }
        // solve(nums,index,subset,ans);
        
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        int index = 0;
        List<Integer> subset = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        solve(nums,index,subset,ans);
        return ans;
    }
}