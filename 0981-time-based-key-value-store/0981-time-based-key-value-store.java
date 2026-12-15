class TimeMap {

    private class Entry{
        public String value;
        public int timeStamp;

        Entry(int timeStamp,String value){
            this.timeStamp=timeStamp;
            this.value=value;
      
        }
    }

    Map<String,List<Entry>> map=new HashMap();

    public TimeMap() {
        
        
    }
    
    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key)){
            map.put(key,new ArrayList<>());
        }

        List<Entry> timeStampValues=map.get(key);
        timeStampValues.add(new Entry(timestamp,value));
 
    }
    
    public String get(String key, int timestamp) {
        List<Entry> list = map.get(key);
        if(list==null){
            return "";
        }

        
        int left=0;
        int right=list.size()-1;
         String res="";

        while(left<=right){
            int mid=left+(right-left)/2;
           
            if(list.get(mid).timeStamp<=timestamp){
                res=list.get(mid).value;
                left=mid+1;

            }
            else{
                right=mid-1;
            }


        }
        return res;

        
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */