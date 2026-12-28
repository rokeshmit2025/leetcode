class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap<>();
        mp.put(0,1);
     int preSum = 0;
     int cnt = 0;
    for(int i=0; i<nums.length; i++) {
        preSum += nums[i];
        int del = preSum - k;
        if(mp.containsKey(del))
        {
        cnt += mp.get(del);
        } 
        if(mp.containsKey(preSum)) {
            int dummy = mp.get(preSum); 
       mp.put(preSum,dummy+1);
        }
        else mp.put(preSum,1);

    }
        
     return cnt;
    }
}