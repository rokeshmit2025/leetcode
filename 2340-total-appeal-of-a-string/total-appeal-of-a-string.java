class Solution {
    public long appealSum(String s) {
        long total = 0;
        long curr = 0;
        int [] alp = new int[26];
        for(int i=1; i<=s.length(); i++){
            int c = s.charAt(i-1) - 'a';
            curr += i - alp[c];
            total+=curr;
            alp[c] = i;
        }

        return total; 
    }
}