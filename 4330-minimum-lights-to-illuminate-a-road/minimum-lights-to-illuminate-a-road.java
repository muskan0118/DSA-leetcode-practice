class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] visible = new int[n+1];
        int ans = 0;

        //markder start as 1 and end + 1 as -1
        for(int i = 0; i<n ; i++){
            if(lights[i]>0){
                int start = Math.max(0, i - lights[i]);
                int end = Math.min(n - 1, i + lights[i]);
                visible[start]++;
                visible[end+1]--;
            }
        }

        //extraRight remembers how far our last additional bulb can illuminate.
        int extraRight = -1;
        int coverage = 0;

        for(int i = 0; i<n; i++){
            coverage += visible[i];
            if(coverage > 0 || i <= extraRight){
                continue;
            }

            ans++;
            int pos = Math.min(n - 1, i + 1);
            extraRight = pos + 1;
        }
        return ans;

        // for(int i = 0 ; i< lights.length; i++){
        //     if(lights[i]>0){
        //         int start = Math.max(0, i - lights[i]);
        //         int end = Math.min(n - 1, i + lights[i]);

        //         while(start<=end){
        //             visible[start] = true;
        //             start++;
        //         }
        //     }
        // }

        // for(int i = 0; i<visible.length; i++){
        //     if(!visible[i]){
        //         ans++;
        //         int pos = Math.min(i + 1, n - 1);

        //         int start = Math.max(0, pos - 1);
        //         int end = Math.min(n - 1, pos + 1);
        //         while(start<=end){
        //             visible[start] = true;
        //             start++;
        //         }
        //     }
        // }
        // return ans;
    }
}