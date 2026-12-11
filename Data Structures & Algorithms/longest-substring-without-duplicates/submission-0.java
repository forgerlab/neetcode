class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashSet<Character> hash = new HashSet<>();
        int maxLen = 0, left=0;

        for(int right = 0;right<s.length();right++) {
           while(hash.contains(s.charAt(right))) 
            {
                hash.remove(s.charAt(left++));
            }
            hash.add(s.charAt(right));
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}
