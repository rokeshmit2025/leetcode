class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long sum=0;
        for(int i=0;i<n;i++){
            int max=Integer.MIN_VALUE;
            int min=Integer.MAX_VALUE;
            for(int j=i;j<n;j++){
                max=Math.max(nums[j],max);
                min=Math.min(nums[j],min);
             sum+=(long) max - min;
            }
        }
        return sum;
        }
}