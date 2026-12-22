class Solution {
    public int minDeletion(String s, int k) {
        int count[]=new int[26];
        int n = s.length(),dist=0;
        for(int i=0; i<n; i++){
            count[(int)s.charAt(i) - 'a']++;
        }
        Arrays.sort(count);
        for(int i=25;i>=0;i--){
            if(count[i]==0) break;
            
            dist++;
        }
        if(dist>k){
            int del=0;
            for(int i=0; i<26;i++){
                if((count[i]!=0) && (dist>k)){
                     del+=count[i];
                     dist--;
                }
                else if(dist==k) break;
            }
            return del;
        }
        return 0;
    }
}