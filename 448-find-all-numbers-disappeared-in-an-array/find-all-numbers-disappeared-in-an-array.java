class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        //Sort the array
        Arrays.sort(nums);
         
         List<Integer> ans =new ArrayList<>(); 
        for(int i=0;i<nums.length;i++){
             if(BS(i+1,nums)) ans.add(i+1);
        }
        return ans;
    }
    boolean BS(int target,int[]nums){
        int low=0,high=nums.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(target==nums[mid]) return false;
            else if(target<nums[mid]) high=mid-1;
            else low=mid+1;
        }
        return true;
    }
}