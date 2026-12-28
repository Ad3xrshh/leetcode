class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] lighting = new int[n+1];
        for (int i=0;i<n;i++){
            if (lights[i]>0){
                int left = Math.max(0,i-lights[i]);
                int right = Math.min(n-1,i+lights[i]);
                lighting[left]++;
                lighting[right+1]--;
            }
        }

        int current = 0;
        int added = 0;
        int i = 0;
        while (i<n){
            current += lighting[i];
            if (current>0){
                i++;
            } else {
                added++;
                for (int j=i+1;j<Math.min(n,i+3);j++){
                    current += lighting[j];
                }
                i = i+3;
            }
        }
        return added;
    }
}