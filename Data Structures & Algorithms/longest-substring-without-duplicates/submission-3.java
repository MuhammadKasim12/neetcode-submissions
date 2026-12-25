class Solution {
    public int lengthOfLongestSubstring(String s) {
        // TODO: implement
        int left=0;
        Map<Character,Integer> map=new HashMap<>();
        int maxLen =0;
        for(int right=0;right<s.length();right++){
            char key = s.charAt(right);
            if(map.get(key)!=null){
                left=Math.max(left,map.get(key)+1);
            }
            map.put(key,right);
            maxLen = Math.max(maxLen,(right-left+1));
        }
        return maxLen;
    }
}
