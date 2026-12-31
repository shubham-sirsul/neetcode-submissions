class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int merg[] =  new int[nums1.length+nums2.length];
        int a=0;
        for(int i : nums1){
            merg[a] = i;
            a++;
        }

        for(int i : nums2){
            merg[a++] = i;
        }
        Arrays.sort(merg);
        if(merg.length%2==1){ // odd length
            return merg[merg.length/2];
        }else{
            return (merg[(merg.length/2)-1] + merg[merg.length/2])/2.0;
        }
    }
}
