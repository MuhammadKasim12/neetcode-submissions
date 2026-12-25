class Solution {
    public int characterReplacement(String s, int k) {
        int maxSubstringLength=0;
        int left=0;
        int maxFrequency=0;
        Map<Character,Integer> map = new HashMap<>();
        for (int right=0;right<s.length();right++){
            char c = s.charAt(right);
            map.put(c,map.getOrDefault(c,0)+1);
            maxFrequency=Math.max(maxFrequency,map.get(c));
            if((right-left+1-maxFrequency)>k){
                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);
                left++;
            }
            maxSubstringLength= Math.max(maxSubstringLength,(right-left+1));
        }

        return maxSubstringLength;
    }
}
