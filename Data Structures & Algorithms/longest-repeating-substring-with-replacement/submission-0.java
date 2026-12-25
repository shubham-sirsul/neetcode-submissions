class Solution {
    public int characterReplacement(String s, int k) {
          int maxLength = 0;
            HashMap<Character, Integer> map = new HashMap<>();

            int maxFreq = 0;
            int i=0;
            int j=0;
            while(j<s.length()){
                
                char ch = s.charAt(j);

            
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            
                maxFreq = Math.max(map.get(ch), maxFreq);
            
                int replecements = j-i+1 - maxFreq;
            

                while(replecements>k){
                    map.put(s.charAt(i),map.get(s.charAt(i))-1);
                     i++;
                     replecements = j-i+1 - maxFreq;
                }
                if(replecements<=k){
                    maxLength = Math.max(maxLength, j-i+1);
                } 

                j++;
            }
            
        
        return maxLength;
    }
}
