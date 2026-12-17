class Solution {
    public int longestArithmetic(int[] nums) {
       int n=nums.length;
       int ans=3;
       int let=2;
       for(int i=2;i<n;i++){
        if(nums[i]-nums[i-1]==nums[i-1]-nums[i-2]) let++;
        else let=2;
        ans=Math.max(ans,Math.min(n,let+1));
       } 
       for(int i=1;i<n-1;i++){
        int diff=nums[i+1]-nums[i-1];
        if(diff%2!=0) continue;
        diff/=2;
        if(nums[i]-nums[i-1]==diff) continue;
        int left=1;
        for(int j=i-1;j>0;j--){
            if(nums[j]-nums[j-1]!=diff) break;
            left++;
        }
        int right=1;
        for(int j=i+1;j<n-1;j++){
            if(nums[j+1]-nums[j]!=diff) break;
            right++;
        }
         ans=Math.max(ans,left+1+right);
       }
       return ans;
    }
}