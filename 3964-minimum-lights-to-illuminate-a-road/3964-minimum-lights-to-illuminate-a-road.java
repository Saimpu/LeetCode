class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        boolean[] visible = new boolean[n];
        for(int i = 0; i < n; i++){
            if(lights[i] > 0){
                int min = Math.max(0, i - lights[i]);
                int max = Math.min(n - 1, i + lights[i]);

                diff[min]++;
                diff[max + 1]--;
            }
        }
        int sum = 0;
        for(int i = 0; i < n; i++){
            sum += diff[i];
            visible[i] = sum > 0;
        }

        // Greedy approach
        int c = 0;
        int i = 0;

        while(i < n){
            if(!visible[i]){
                c++;
                i += 3;
            }else{
                i++;
            }
        }

        return c;
    }
}