class Solution {
    public void solve(int[] candidates, int target,List<Integer> comb, List<List<Integer>> ans, int index){
        if(target==0){
            ans.add(new ArrayList<>(comb));
            return;
        }
        if(index>= candidates.length){
            return;
        }

        if(target<0){
            return;
        }

        //include
        comb.add(candidates[index]);
        solve(candidates, target - candidates[index], comb, ans, index);
        //exclude
        comb.remove(comb.size()-1);
        solve(candidates, target, comb, ans, index+1);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> comb = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        int index = 0;
        solve(candidates, target, comb, ans, index);
        return ans;
    }
}