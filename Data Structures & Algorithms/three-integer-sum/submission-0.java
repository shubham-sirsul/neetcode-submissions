class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        HashMap<Integer,Integer> hs= new HashMap();
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            hs.put(nums[i],i);
        }
         List<List<Integer>> ans = new ArrayList();
        for(int i=0;i<nums.length;i++){
            if (i > 0 && nums[i] == nums[i - 1]) continue;  // skip  duplicate i 
            for(int j=i+1;j<nums.length;j++){
                if (j > i + 1 && nums[j] == nums[j - 1]) continue; // 3. Skip duplicate 'j'
               int target = -(nums[i] + nums[j]);
                // <-- 2. MUST check that the 3rd element's index is greater than j
                if (hs.containsKey(target) && hs.get(target) > j) {
                   ans.add(new ArrayList<>(Arrays.asList(nums[i], nums[j], target)));
                }
            }
        }
        return ans;
    }
}
