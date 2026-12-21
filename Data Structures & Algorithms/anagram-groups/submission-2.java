class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> countMap = new HashMap<>();
        
        for(String str:strs){
            String sorted =str.chars().sorted().mapToObj(c -> String.valueOf((char) c)).collect(Collectors.joining());            
          if (!countMap.containsKey(sorted)) {
    List<String> list = new ArrayList<>();
    list.add(str);
    countMap.put(sorted, list);
} else {
    countMap.get(sorted).add(str);
}
        }
List<List<String>> result = new ArrayList<>(countMap.values());

        return result;
        
    }
}
