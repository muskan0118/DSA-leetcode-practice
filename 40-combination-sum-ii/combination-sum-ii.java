class Solution {
    public void solve(int[] candidates, int target,List<List<Integer>> ans,List<Integer> comb, int index){
        if(target==0){
            ans.add(new ArrayList<>(comb));
            return;
        }

        if(index >= candidates.length || target<0){
            return;
        }

        //include
        comb.add(candidates[index]);
        solve(candidates, target - candidates[index], ans, comb, index+1);

        //backtrack
        comb.remove(comb.size()-1);

        //exclude
        while(index+1 <candidates.length && candidates[index] == candidates[index+1]){
            index++;
        }

        solve(candidates, target, ans, comb, index+1);

    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> comb = new ArrayList<>();
        Arrays.sort(candidates);
        int index = 0;
        solve(candidates, target, ans, comb, index);
        return ans;
    }
}