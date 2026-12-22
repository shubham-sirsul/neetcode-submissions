class Solution {
    public int[] twoSum(int[] nums, int target) {
        int j=nums.length-1;
        int i=0;
        while(i<j){
            if( nums[j]+nums[i]>target) j--;
            else if(nums[j]+nums[i]<target) i++;
            else{
                return new  int []{i+1,j+1};
            }
        }
         return new  int []{i+1,j+1};
    }
}
