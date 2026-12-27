class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
        return false;
        HashMap<Character, Integer> heatMap = new HashMap<>();
        for (char c : s.toCharArray()){
            if (heatMap.containsKey(c))
            heatMap.put(c, heatMap.get(c) + 1);
            else
            heatMap.put(c, 1);
        }

        for (char x : t.toCharArray()){
            if (heatMap.containsKey(x) && heatMap.get(x) > 0){
                heatMap.put(x, heatMap.get(x) - 1);
            }
            else 
            return false;
        }
        return true;
    }
}
