class Solution {
    public int[] findErrorNums(int[] nums) {
        int n=nums.length;
       // int arr[]=new int[2];
         int arr2[]=new int[n+1];
         for(int num:nums){
            arr2[num]++;
         }
         int duplicate=-1,missing=-1;
         for(int i=1;i<=n;i++){
            if(arr2[i]==2) duplicate=i;
            if(arr2[i]==0) missing=i;
         }
        return new int[]{duplicate,missing};
    };
}