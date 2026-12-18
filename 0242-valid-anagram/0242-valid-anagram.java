class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())
        {
            return false;
        }
        Map<Character,Integer> maps=new HashMap<>();
        Map<Character,Integer> mapt=new HashMap<>();

        for(int i=0;i<s.length();i++)
        {
            maps.put(s.charAt(i),maps.getOrDefault(s.charAt(i),0)+1);
            mapt.put(t.charAt(i),mapt.getOrDefault(t.charAt(i),0)+1);

        }
        for(char c:s.toCharArray())
        {
            if(!maps.get(c).equals(mapt.get(c)))
            {
                return false;
            }
        }
        return true;

    }
}