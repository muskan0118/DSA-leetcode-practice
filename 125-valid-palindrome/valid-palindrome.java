class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        StringBuilder ans = new StringBuilder();
        
        for(int i = 0; i< s.length(); i++){
            char ch = s.charAt(i);
            if(ch>='a' && ch <= 'z' || ch >= '0' && ch<= '9'){
                ans.append(ch);
            }
        }
        int i = 0;
        int j = ans.length() -1;
        while(i<=j){
            if(ans.charAt(i)==ans.charAt(j)){
                i++;
                j--;
            }else{
                return false;
            }
        }
        return true;
    }
}