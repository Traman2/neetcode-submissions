class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> dictionary = new HashSet<>();

        for(int num : nums) dictionary.add(num);
        int max = 0;

        for(int num : dictionary){
            if(!dictionary.contains(num - 1)){
                int count = 1;
                while(dictionary.contains(num + count)) count++;
                max = Math.max(count, max);
            }
        }

        return max;
    }
}