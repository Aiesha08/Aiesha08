class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        Map<Character,Integer> mapr= new HashMap<>();
        Map<Character,Integer> mapm= new HashMap<>();
        for(char c:ransomNote.toCharArray())
        {
            mapr.put(c,mapr.getOrDefault(c,0)+1);

        }
        for(char n:magazine.toCharArray())
        {
            mapm.put(n,mapm.getOrDefault(n,0)+1);

        }
        for(Map.Entry<Character,Integer> entry:mapr.entrySet())
        {
            char key=entry.getKey();
            int val=entry.getValue();

            if(mapm.get(key)==null || mapm.get(key)<val)
            {
                return false;
            }
            System.out.println(mapm.get(key));

        }
        return true;
        
    }
}