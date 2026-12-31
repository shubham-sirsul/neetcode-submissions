
class Obj implements Comparable<Obj> {

    int timeStamp;
    String value;

    public Obj(int timeStamp, String value) {
        this.timeStamp = timeStamp;
        this.value = value;
    }

    @Override
    public int compareTo(Obj other) {
        return Integer.compare(this.timeStamp, other.timeStamp);
    }
}
class TimeMap {
    HashMap<String,List<Obj>> hm;
    public TimeMap() {
        hm= new HashMap();
    }
    
    public void set(String key, String value, int timestamp) {
        if(hm.containsKey(key)){
            hm.get(key).add(new Obj(timestamp,value));
        }else{
            hm.put(key,new ArrayList<>());
            hm.get(key).add(new Obj(timestamp,value));
        }

        Collections.sort(hm.get(key)); 
    }
    
    public String get(String key, int timestamp) {   
           if (!hm.containsKey(key)) {
            return "";
        }
        String ans="";
        List<Obj> ls = hm.get(key);
        int i=0;
        int j = ls.size()-1;

        while(i<=j){
            int mid = (i+j)/2;

            if(ls.get(mid).timeStamp<=timestamp){
                ans = ls.get(mid).value;
                  i=mid+1;
            }else{
                j=mid-1;
            }
        }

        return ans;
    }
}
