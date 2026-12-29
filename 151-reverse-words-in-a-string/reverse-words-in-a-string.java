class Solution {
    public String reverseWords(String s) {
        s = s.trim();
        String[] words = s.split(" ");
        String ans = "";

        for(int i = words.length-1; i>=0; i--){
            if(words[i]==""){
                continue;
            }
            ans = ans + words[i] + " ";
        }
        ans = ans.trim();
        return ans;
    }
}