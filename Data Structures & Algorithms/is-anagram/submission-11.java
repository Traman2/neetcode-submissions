class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        HashMap<Character, Integer> charToCountS = new HashMap<>();
        HashMap<Character, Integer> charToCountT = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            char keyS = s.charAt(i);
            char keyT = t.charAt(i);

            charToCountS.putIfAbsent(keyS, 0);
            charToCountS.put(keyS, charToCountS.get(keyS) + 1);

            charToCountT.putIfAbsent(keyT, 0);
            charToCountT.put(keyT, charToCountT.get(keyT) + 1);
        }
        
        return charToCountS.equals(charToCountT);
    }
}
