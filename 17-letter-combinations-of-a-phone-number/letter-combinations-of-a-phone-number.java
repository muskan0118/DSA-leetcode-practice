class Solution {
    public void solve(int index, String digits, List<String> ans, StringBuilder output,Map<String,String> map){
       
        if(index>=digits.length()){
            String str = output.toString();
            ans.add(str);
            return;
        }

        String current = map.get(digits.charAt(index)+"");

        for(int i = 0; i<current.length(); i++){
            solve(index+1, digits, ans, output.append(current.charAt(i)), map);
            output.deleteCharAt(output.length()-1); 
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        //String output = "";
        StringBuilder output = new StringBuilder();
        Map<String,String> map = new HashMap<>();
        map.put("2","abc");
        map.put("3","def");
        map.put("4","ghi");
        map.put("5","jkl");
        map.put("6","mno");
        map.put("7","pqrs");
        map.put("8","tuv");
        map.put("9","wxyz");

        int index = 0;

        solve(index, digits, ans, output, map);
        return ans;

    }
}