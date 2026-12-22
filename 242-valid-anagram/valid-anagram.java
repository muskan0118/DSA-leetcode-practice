class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();
        Arrays.sort(sArray);
        Arrays.sort(tArray);
        return Arrays.equals(tArray,sArray);
        

        // Map<Character,Integer> map = new HashMap<>();


        // //int ans = 0;
        // for(char ch: s.toCharArray()){
        //     map.put(ch, map.getOrDefault(ch,0)+1);
        //     //ans = ans ^ ch;
        // }

        // for(char ch: t.toCharArray()){
        //     if(!map.containsKey(ch)){
        //         return false;
        //     }

        //     map.put(ch, map.getOrDefault(ch,0)-1);

        //     if(map.get(ch) == 0){
        //         map.remove(ch);
        //     }
        // }

        // if(map.size()==0){
        //     return true;
        // }
        // return false;  
    }
}