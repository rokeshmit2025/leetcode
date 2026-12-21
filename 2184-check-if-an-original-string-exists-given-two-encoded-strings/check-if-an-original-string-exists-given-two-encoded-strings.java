class Solution {
         private String s1,s2;
        private int n,m;
        Boolean[][][] memo;
        public boolean possiblyEquals(String s1,String s2){
            this.s1=s1;
            this.s2=s2;
            n=s1.length();
            m=s2.length();
            memo= new Boolean[n + 1][m + 1][2001];
            return dfs(0, 0, 0);
        }
        public boolean dfs(int i,int j,int diff){
            if(i == n && j == m ) return diff == 0;
            if(memo[i][j][diff + 1000]!= null) return memo[i][j][diff + 1000];
            boolean res = false;
            if(diff == 0){
                if(i<n  && j < m && Character.isLetter(s1.charAt(i)) && Character.isLetter(s2.charAt(j))){
                    if(s1.charAt(i) == s2.charAt(j)) res = dfs(i + 1, j + 1,0);
                }
                else if(i < n && Character.isDigit(s1.charAt(i))){
                    res = readS1( i, j, diff);
                }
                else if(j < m && Character.isDigit(s2.charAt(j))){
                    res = readS2(i, j, diff);
                }
            }
            else if(diff > 0){
                if(j < m){
                    if(Character.isDigit(s2.charAt(j))) res = readS2(i, j, diff);
                    else res = dfs(i, j + 1, diff - 1);
                }
            }
            else {
                if(i < n){
                    if(Character.isDigit(s1.charAt(i))) res=readS1(i, j, diff);
                    else res = dfs(i+1, j, diff + 1);
                }
            }
            return memo[i][j][diff + 1000] = res;
            }
        private boolean readS1(int i,int j, int diff){
            int num=0;
            for(int k = i;k < n && k < i + 3 && 
            Character.isDigit(s1.charAt(k));k++){
                num = num * 10 + (s1.charAt(k) - '0');
                if(dfs(k+1, j, diff + num)) return true;
            }
            return false;
        }
         private boolean readS2(int i,int j, int diff){
            int num=0;
            for(int k = j;k < m && k < j + 3 && Character.isDigit(s2.charAt(k));k++){
                num = num * 10 + (s2.charAt(k) - '0');
                if(dfs(i, k+1, diff - num)) return true;
            }
            return false;
        }
    }