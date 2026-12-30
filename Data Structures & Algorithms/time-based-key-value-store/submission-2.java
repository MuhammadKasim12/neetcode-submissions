class TimeMap {

     private Map<String, List<DataPoint>> map;
    public TimeMap() {
        // TODO: initialize
        map=new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        List<DataPoint> datapoints = map.get(key);
        if(datapoints==null){
            datapoints = new ArrayList<>();
            map.put(key,datapoints);
        }
        datapoints.add(new DataPoint(value,timestamp));
        // TODO: implement
    }

    public String get(String key, int timestamp) {
        // TODO: implement
        
        List<DataPoint> list = map.get(key);
        if(list==null){
            return "";
        }
        int left=0;
        int right=list.size()-1;
        String result="";
        while(list !=null && left<=right){
            int mid=left+(right-left)/2;
            if(list.get(mid).timeStamp<=timestamp){
                result= list.get(mid).value;
                left=mid+1;
            }
            else {
                right=mid-1;
            }
        }
        return result;
    }

     private class DataPoint {
        String value;
        int timeStamp;
        public DataPoint(String value,int timeStamp){
            this.timeStamp=timeStamp;
            this.value=value;
        }
    }
}
