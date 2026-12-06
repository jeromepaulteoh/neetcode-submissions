class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> hashtable = new HashMap<>();
        char[] p = s.toCharArray();
        char[] q = t.toCharArray();
        for (char a : p) {
            hashtable.put(a, hashtable.getOrDefault(a, 0) + 1);
        }
        for (char b : q) {
            hashtable.put(b, hashtable.getOrDefault(b, 0) - 1);
        }
        for (int j : hashtable.values()) {
            if (j > 0 || j < 0) return false;
        }
        return true;
        
    }
}
