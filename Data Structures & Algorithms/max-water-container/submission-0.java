class Solution {
    public int maxArea(int[] nums) {
        int maxArea =0;
        int i=0;
        int j=nums.length-1;

        while(i<j){
            int minh = Math.min(nums[i],nums[j]);
            int area = minh *(j-i);

            maxArea = Math.max(area,maxArea);
            if(nums[i]<nums[j]) i++;
            else if(nums[i]>nums[j]) j--;
            else{
                i++;
                j--;
            }
        }
        return maxArea;
    }
}
