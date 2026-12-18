class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n=nums.length;
        //prefix sum of nums and cost
        long[] prefixNums=new long[n+1];
        long [] prefixCost =new long[n+1];
        for(int i=0;i<n;i++){
            prefixNums[i + 1]=prefixNums[i]+nums[i];
            prefixCost[i + 1]=prefixCost[i] + cost[i];
    
        }
        //dp[i]=Minimum cost to divide the first i elements

        long[] dp =new long[n+1];
        Arrays.fill(dp,Long.MAX_VALUE);
        dp[0]=0;

        //Consider every possible ending position 
        for(int i=1;i<=n;i++){
        //Try every possible starting position
        for(int j=0;j<i;j++){
            //Sum of cost values in the last subarray[j...i-1]
            long subarrayCost=prefixCost[i]-prefixCost[j];
            //SUm of nums from index 0 to i-1
            long totalNums = prefixNums[i];
            //Cost contributed by the number of subarrys
            long partitionCost = (long) k*(prefixCost[n]- prefixCost[j]);
            //Total Cost = previous partitions + current partition 
            long currentCost =dp[j] + totalNums * subarrayCost + partitionCost;
            dp[i] = Math.min(dp[i],currentCost);


        }
    }
    return dp[n];
    }
}