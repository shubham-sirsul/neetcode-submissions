class Solution {

    public String encode(List<String> strs) {
         if(strs.size()==0) return "";
        StringBuilder sb = new StringBuilder();
        for(String s:strs){
        sb.append('`');
            sb.append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        
        List<String> ans  = new ArrayList<>();
        if(str.length()==0) return ans;
        int a=1;
        for(int i=1;i<str.length();i++){
            if(str.charAt(i)=='`'){
                ans.add(str.substring(a,i));
                a=i+1;
            }

        }
        ans.add(str.substring(a,str.length()));
        return ans;
    }
}
