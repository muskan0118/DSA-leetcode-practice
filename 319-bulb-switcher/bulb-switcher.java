class Solution {
    // public void solve(int[] arr, int n, int index){
    //     if(index>n){
    //         return;
    //     }

    //     for(int i = index-1; i<arr.length; i += index){
    //         arr[i] = 1 - arr[i];
    //     }
    //     solve(arr, n, index+1);
    // }
    public int bulbSwitch(int n) {
        return (int)Math.sqrt(n);

        // if(n==0){
        //     return 0;
        // }
        // int[] arr = new int[n];
        // //round 1
        // Arrays.fill(arr, 1);
        // //arr inikized to zero zero-->on, one-->off
        // for(int i = 2; i<= n; i ++){
        //     for(int j = i - 1; j< arr.length; j += i){
        //         arr[j] = 1 - arr[j];
        //     }

        // }
        // //solve(arr,n,index);
        // int count = 0;
        // for(int i = 0; i< arr.length; i++){
        //     if(arr[i]==1){
        //         count++;
        //     }
        // }
        // return count;

    }
}