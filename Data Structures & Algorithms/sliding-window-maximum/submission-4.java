class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        if(nums.length==1) return nums;

        int nge[] = new int [nums.length];
        int ans[] = new int [nums.length-k+1];
        Stack<Integer> st = new Stack<>();
        int x = 0;
        st.push(nge.length-1);
        nge[nums.length-1] =nums.length;

        // get next greater element 
        for(int i=nums.length-2;i>=0;i--){
            while(st.size()>0 && (nums[i]>=nums[st.peek()])){
                st.pop();
            }
            if(st.size()==0){
            nge[i] = nums.length;
            
            } else {
                nge[i] = st.peek();
            }
            st.push(i);

        }
        int j=0;
        for(int i=0;i<nums.length-k+1;i++){
            if(j>i+k-1) j=i;
            int max =0;
            while(j<i+k){
                max = nums[j];
                j=nge[j];
            }
            ans[x++] = max; 
        }
        return ans;
    }
}
