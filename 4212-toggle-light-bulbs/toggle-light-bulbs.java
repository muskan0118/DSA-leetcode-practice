class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        boolean[] status = new boolean[101];
    
        for(int i = 0; i<bulbs.size(); i++){
            int target = bulbs.get(i);
            status[target] = !status[target];
        }

        //Collections.sort(bulbs);
        for(int i =1; i< status.length; i++){
            if(status[i]){
                ans.add(i);
            }
        }
        // for(int i = 0; i<bulbs.size(); i++){
        //     if(status[bulbs.get(i)]==true){
        //         ans.add(bulbs.get(i));
        //     }
        //     while(i+1 <bulbs.size() && bulbs.get(i) == bulbs.get(i+1)){
        //         i++;
        //     }
        // }
        return ans;
    }
}