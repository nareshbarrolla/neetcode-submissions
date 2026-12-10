class TimeMap {

    HashMap<String, TreeMap<Integer, String>> inputMap;

    public TimeMap() {        
        inputMap = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(inputMap.containsKey(key)){
           TreeMap<Integer, String> timeStampToValueMap = inputMap.get(key); 
           timeStampToValueMap.put(timestamp, value);
        }else{
           TreeMap<Integer, String> timeStampToValueMap = new TreeMap<>();
           timeStampToValueMap.put(timestamp, value);
           inputMap.put(key, timeStampToValueMap);
        }            
    }
    
    public String get(String key, int timestamp) {
        if(inputMap.containsKey(key)){
            TreeMap<Integer, String> timeStampToValueMap = inputMap.get(key);
            if(timeStampToValueMap.floorKey(timestamp) != null){
                return timeStampToValueMap.get(timeStampToValueMap.floorKey(timestamp));
            }else{
               return "";
            }
        }else{
            return "";
        }
    }
}
