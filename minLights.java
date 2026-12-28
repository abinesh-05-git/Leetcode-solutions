class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] prefix = new int[n+1];
        for(int i = 0;i<n;i++){
            if(lights[i] > 0){
                int max = Math.max(i - lights[i],0);
                int min = Math.min(n-1,i+lights[i]);
                prefix[max]++;
                prefix[min+1]--;
            }
        }
        int tot = 0;
        int i = 0;
        int dark = 0;
        int sum = 0;
        while(i<n){
            sum += prefix[i];
            if(sum == 0){
                dark++;
            }
            else{
                tot += (dark+2)/3;
                dark = 0;
            }
            i++;
        }
        tot += (dark + 2) / 3;
        return tot;
    }
}
