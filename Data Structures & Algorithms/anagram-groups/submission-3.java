class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> keyToAnagrams = new HashMap<>();

        for(String str : strs){
            char[] charArr = str.toCharArray();
            Arrays.sort(charArr);
            String key = new String(charArr);
            keyToAnagrams.putIfAbsent(key, new ArrayList<>());
            keyToAnagrams.get(key).add(str);
        }

        return new ArrayList<>(keyToAnagrams.values());
    }
}
