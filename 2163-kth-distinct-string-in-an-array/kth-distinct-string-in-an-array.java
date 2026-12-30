class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> map = new LinkedHashMap<>();
        int i =1;
        for(String a: arr){
            map.put(a, map.getOrDefault(a,0)+1);
        }

        for(Map.Entry<String,Integer> element : map.entrySet() ){
            if(element.getValue()>1){
                continue;
            }
            
            if(k==1){
                return element.getKey();
            }
            k--;    
        }
        return "";
    }
}