class Solution {
    public void solve(int k, int n, int[] arr,int index, List<List<Integer>> ans,List<Integer> comb){
        if(comb.size()>k){
            return;
        }
        if(n==0 && comb.size()==k){
            ans.add(new ArrayList<>(comb));
            return;
        }
        
        if(index>= arr.length || n<0){
            return;
        }

        //include
        comb.add(arr[index]);
        solve(k, n - arr[index],arr,index +1 ,ans,comb);

        //backtrack
        comb.remove(comb.size()-1);

        //exclude
        solve(k,n,arr,index +1 ,ans,comb);
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> comb = new ArrayList<>();
        int index = 0;

        int[] arr = new int[9];
        for(int i = 0; i< arr.length; i++){
            arr[i] = i+1;
        }

        solve(k,n,arr,index,ans,comb);
        return ans;
    }
}