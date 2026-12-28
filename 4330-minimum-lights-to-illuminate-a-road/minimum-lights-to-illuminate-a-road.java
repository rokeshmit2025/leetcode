class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int illu[] = new int[n + 1];
        for(int i=0; i<n; i++) {
            if(lights[i] > 0) {
                int left = Math.max(0,i - lights[i]);
                int right = Math.min(n - 1,i + lights[i]);
                illu[left]++;
                illu[right + 1]--;
            }
        }
        int res = 0, currentillu = -1, sum = 0;
        for(int i=0;i<n; i++) {
            sum += illu[i];
            if( sum == 0 &&  i > currentillu) {
                res++;
                currentillu = i + 2;
            }
        }
        return res;
    }
}