class Solution {
    public int longestConsecutive(int[] nums) {
       
       Arrays.sort(nums);
        int maxCount =1;
        int count=1;
        int n=nums.length;
        if(n<=1){
            return n;
        }
        for(int i=0;i<n-1;i++){
            if (nums[i] == nums[i + 1]) 
                // Skip duplicates without resetting count
                continue;
            if(nums[i]+1 == nums[i+1]){
                count++;
            }else{
                maxCount = Math.max(maxCount,count);
                count=1;
            }
        }
        return  maxCount = Math.max(maxCount,count);
    }
}
