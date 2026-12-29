class Solution {
    public String reverseWords(String s) {
        s = s.trim();
        String[] words = s.split(" ");
        StringBuilder ans = new StringBuilder();

        for(int i = words.length-1; i>=0; i--){
            if(words[i]==""){
                continue;
            }
            ans.append(words[i] + " ");
        }
        //ans.trim();
        return ans.toString().trim();
    }
}