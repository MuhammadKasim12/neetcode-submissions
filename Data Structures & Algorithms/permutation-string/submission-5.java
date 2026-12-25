class Solution {
    public static boolean checkInclusion(String s1, String s2) {
        // TODO: implement
        if(s1.length()>s2.length())
        {   
            return false;
        }
        int[] s1Frequency = new int[26];
        int[] windowFrequency = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            s1Frequency[s1.charAt(i) - 'a']++;
            windowFrequency[s2.charAt(i) - 'a']++;
        }
        if(Arrays.equals(s1Frequency,windowFrequency)){
            return true;
        };

        for(int end=s1.length();end<s2.length();end++){
            int start=end-s1.length();
            windowFrequency[s2.charAt(end)-'a']++;
            windowFrequency[s2.charAt(start)-'a']--;
            if(Arrays.equals(s1Frequency,windowFrequency)){
                return true;
            }
        }

        return false;
    }
}
