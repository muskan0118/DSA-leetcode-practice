class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        String check = "";
        for(int i = 0 ; i< words.length; i++){
            check = check + words[i];

            if(s.equals(check)){
                return true;
            }
        }
        return false;
        
    }
}