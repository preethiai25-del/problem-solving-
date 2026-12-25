class Solution  {
    public boolean isAnagram(String s, string t){
        if(s.length()  != t.length())
        {
            return false;
        }
        HashMap<Character, integer > map = new HashMap<>();
        for(int i = 0; i < s.length(); i++)
        {
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(i);
            map.put(ch1, map.getOrDefault(ch1, 0) + 1);
            map.put(ch2, map.getOrDefault(ch2, 0) - 1);
        }    
        for (int i : map.values())
            {
                if(i != 0)
                 (
                  return false;
                )            
        return true;
    }
}
