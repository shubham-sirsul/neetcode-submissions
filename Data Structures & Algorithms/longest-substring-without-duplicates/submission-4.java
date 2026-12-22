class Solution {
    public int lengthOfLongestSubstring(String s) {
         int j=0;
         HashSet<Character> hs = new HashSet();
         int maxsize = 0;
        for(int i=0;i<s.length();i++){
            if(hs.contains(s.charAt(i))){
                while(j<i){
                    hs.remove(s.charAt(j));
                    j++;
                    if(s.charAt(j-1)==s.charAt(i)) break;
                   
                }
            }
           
                hs.add(s.charAt(i));
            
            maxsize = Math.max(hs.size(),maxsize);
        }
        return Math.max(hs.size(),maxsize);
    }
}
