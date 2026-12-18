class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        
        // 1. Check if the number of pattern characters matches the number of words
        if (pattern.length() != words.length) {
            return false;
        }
        
        Map<Character, String> map = new HashMap<>();
        
        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String word = words[i];
            
            if (map.containsKey(c)) {
                // 2. Use .equals() to compare String values
                if (!map.get(c).equals(word)) {
                    return false;
                }
            } else {
                // 3. Ensure no other character is already mapped to this word
                if (map.containsValue(word)) {
                    return false;
                }
                map.put(c, word);
            }
        }
        
        return true;
    }
}
