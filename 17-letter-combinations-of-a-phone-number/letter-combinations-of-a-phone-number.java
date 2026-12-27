class Solution {
    public void solve(int index, String digits, List<String> ans, StringBuilder output,String[] map){
       
        if(index>=digits.length()){
            ans.add(output.toString());
            return;
        }

        //for the index--> char to int
        int num = digits.charAt(index) -'0';
        String current = map[num];

        //becoz we have stored a string and digit returns a char we need to convert in a string
        //therefore we use + ""
        //String current = map.get(digits.charAt(index)+"");

        for(int i = 0; i<current.length(); i++){
            solve(index+1, digits, ans, output.append(current.charAt(i)), map);
            //backtrack
            output.deleteCharAt(output.length()-1); 
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        //String output = "";
        StringBuilder output = new StringBuilder();
        //instead of mapping we could use a strign array
        String[] map = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        //Map<String,String> map = new HashMap<>();
        // map.put("2","abc");
        // map.put("3","def");
        // map.put("4","ghi");
        // map.put("5","jkl");
        // map.put("6","mno");
        // map.put("7","pqrs");
        // map.put("8","tuv");
        // map.put("9","wxyz");

        int index = 0;

        solve(index, digits, ans, output, map);
        return ans;

    }
}