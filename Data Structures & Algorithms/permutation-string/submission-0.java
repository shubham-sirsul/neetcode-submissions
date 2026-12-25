class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()){
            return false;
        }

        HashMap<Character,Integer> hm = new HashMap();

        for(int i=0;i<s1.length();i++){
           char ch = s1.charAt(i);
           hm.put(ch, hm.getOrDefault(ch, 0) + 1);
        }
        
        int i=0;
        int j=s1.length()-1;

        while(j<s2.length()){
           HashMap<Character,Integer> hm1 = new HashMap();
            
            for(int a=i;a<=j;a++){
                char ch = s2.charAt(a);
                hm1.put(ch, hm1.getOrDefault(ch, 0) + 1);
            }
            if(hm.equals(hm1)) return true;
            i++;
            j++;
        }

        return false;

    }
}
