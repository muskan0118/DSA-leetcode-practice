class Solution {
    public void solve(int[] nums, int index,List<Integer> subset,List<List<Integer>> ans){
        if(index>=nums.length){
            ans.add(new ArrayList<>(subset));
            return;
        }

        //include
        subset.add(nums[index]);
        solve(nums,index+1, subset,ans);

        subset.remove(subset.size()-1);
        solve(nums,index+1,subset,ans);
    }
    public List<List<Integer>> subsets(int[] nums) {
        int index = 0;
        List<Integer> subset = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        solve(nums,index,subset,ans);
        return ans;
    }
}