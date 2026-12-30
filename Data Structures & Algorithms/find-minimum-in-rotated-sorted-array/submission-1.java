class Solution {
    public int findMin(int[] nums) {
       int i=0;
       int j = nums.length-1;
       int min = Integer.MAX_VALUE; //// for zero rotations 
       if(nums[i]<nums[j]) return nums[i];
       while(i<j){
        int mid = (i+j)/2;
        if(nums[mid]>nums[j]){    
            i= mid+1;
        }else j=mid;
       }
       return nums[i];

    }
}
